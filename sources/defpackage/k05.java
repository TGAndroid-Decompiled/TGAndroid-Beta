package defpackage;

import android.view.FrameMetrics;
import android.view.Window;
public final class k05 implements Window.OnFrameMetricsAvailableListener {
    @Override
    public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i) {
        n05.c(frameMetrics);
    }
}
