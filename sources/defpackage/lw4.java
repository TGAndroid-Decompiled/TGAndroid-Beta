package defpackage;

import android.view.FrameMetrics;
import android.view.Window;
public final class lw4 implements Window.OnFrameMetricsAvailableListener {
    @Override
    public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i) {
        ow4.c(frameMetrics);
    }
}
