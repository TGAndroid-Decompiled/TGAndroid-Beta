package defpackage;

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class vg8 implements Runnable {
    public final byte a;
    public final xg8 b;

    public vg8(xg8 xg8Var, byte b) {
        this.a = b;
        this.b = xg8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xg8 xg8Var = this.b;
        switch (b) {
            case 0:
                vf8 vf8Var = xg8Var.a;
                RadialProgressView radialProgressView = vf8Var.n;
                a8 a8Var = vf8Var.r;
                radialProgressView.setVisibility(4);
                if (vf8Var.G) {
                    vf8Var.G = false;
                    vf8Var.setPlaybackSpeed(vf8Var.F);
                }
                a8Var.setEnabled(true);
                a8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = vf8Var.b;
                if (photoViewer != null) {
                    photoViewer.s();
                    return;
                }
                return;
            default:
                xg8Var.a.h.setVisibility(4);
                return;
        }
    }
}
