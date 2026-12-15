package defpackage;

import android.view.FrameMetrics;
import android.view.Window;
public final class ev4 implements Window.OnFrameMetricsAvailableListener {
    @Override
    public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i) {
        iv4.c(frameMetrics);
    }
}
