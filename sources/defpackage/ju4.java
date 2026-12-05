package defpackage;

import android.view.FrameMetrics;
import android.view.Window;
public final class ju4 implements Window.OnFrameMetricsAvailableListener {
    @Override
    public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i) {
        nu4.c(frameMetrics);
    }
}
