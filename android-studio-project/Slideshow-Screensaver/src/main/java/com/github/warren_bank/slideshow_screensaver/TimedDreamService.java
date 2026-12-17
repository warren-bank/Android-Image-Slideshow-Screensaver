package com.github.warren_bank.slideshow_screensaver;

import android.os.Handler;
import android.os.Looper;
import android.service.dreams.DreamService;

public class TimedDreamService extends DreamService {
  private static final long MS_PER_MINUTE = 60_000L;

  private final Handler handler = new Handler(Looper.getMainLooper());

  private final Runnable endDream = new Runnable() {
    @Override
    public void run() {
      wakeUp(); // Requests that the system wake up and end this dream.
    }
  };

  @Override
  public void onDreamingStarted() {
    super.onDreamingStarted();

    SettingsHelper settings = new SettingsHelper(this);
    long DREAM_DURATION_MS = settings.getWakeUpAfterDuration() * MS_PER_MINUTE;
    if (DREAM_DURATION_MS > 0)
      handler.postDelayed(endDream, DREAM_DURATION_MS);
  }

  @Override
  public void onWakeUp() {
    handler.removeCallbacks(endDream);
    finish();
  }

  @Override
  public void onDreamingStopped() {
    handler.removeCallbacks(endDream);
    super.onDreamingStopped();
  }

  @Override
  public void onDetachedFromWindow() {
    handler.removeCallbacks(endDream);
    super.onDetachedFromWindow();
  }
}
