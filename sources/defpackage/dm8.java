package defpackage;

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class dm8 implements Runnable {
    public final byte a;
    public final fm8 b;

    public dm8(fm8 fm8Var, byte b) {
        this.a = b;
        this.b = fm8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fm8 fm8Var = this.b;
        switch (b) {
            case 0:
                cl8 cl8Var = fm8Var.a;
                RadialProgressView radialProgressView = cl8Var.n;
                c8 c8Var = cl8Var.r;
                radialProgressView.setVisibility(4);
                if (cl8Var.G) {
                    cl8Var.G = false;
                    cl8Var.setPlaybackSpeed(cl8Var.F);
                }
                c8Var.setEnabled(true);
                c8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = cl8Var.b;
                if (photoViewer != null) {
                    photoViewer.s();
                    return;
                }
                return;
            default:
                fm8Var.a.h.setVisibility(4);
                return;
        }
    }
}
