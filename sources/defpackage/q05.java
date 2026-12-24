package defpackage;

import android.view.FrameMetrics;
import android.view.Window;
public final class q05 implements Window.OnFrameMetricsAvailableListener {
    @Override
    public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i) {
        t05.c(frameMetrics);
    }
}
