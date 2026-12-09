package defpackage;

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class ml8 implements Runnable {
    public final byte a;
    public final ol8 b;

    public ml8(ol8 ol8Var, byte b) {
        this.a = b;
        this.b = ol8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ol8 ol8Var = this.b;
        switch (b) {
            case 0:
                lk8 lk8Var = ol8Var.a;
                RadialProgressView radialProgressView = lk8Var.n;
                c8 c8Var = lk8Var.r;
                radialProgressView.setVisibility(4);
                if (lk8Var.G) {
                    lk8Var.G = false;
                    lk8Var.setPlaybackSpeed(lk8Var.F);
                }
                c8Var.setEnabled(true);
                c8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = lk8Var.b;
                if (photoViewer != null) {
                    photoViewer.u();
                    return;
                }
                return;
            default:
                ol8Var.a.h.setVisibility(4);
                return;
        }
    }
}
