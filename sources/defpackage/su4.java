package defpackage;

import android.view.FrameMetrics;
import android.view.Window;
public final class su4 implements Window.OnFrameMetricsAvailableListener {
    @Override
    public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i) {
        wu4.c(frameMetrics);
    }
}
