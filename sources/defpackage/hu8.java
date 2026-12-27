package defpackage;

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class hu8 implements Runnable {
    public final byte a;
    public final ju8 b;

    public hu8(ju8 ju8Var, byte b) {
        this.a = b;
        this.b = ju8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ju8 ju8Var = this.b;
        switch (b) {
            case 0:
                ht8 ht8Var = ju8Var.a;
                RadialProgressView radialProgressView = ht8Var.n;
                c8 c8Var = ht8Var.r;
                radialProgressView.setVisibility(4);
                if (ht8Var.J) {
                    ht8Var.J = false;
                    ht8Var.setPlaybackSpeed(ht8Var.I);
                }
                c8Var.setEnabled(true);
                c8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = ht8Var.b;
                if (photoViewer != null) {
                    photoViewer.t();
                    return;
                }
                return;
            default:
                ju8Var.a.h.setVisibility(4);
                return;
        }
    }
}
