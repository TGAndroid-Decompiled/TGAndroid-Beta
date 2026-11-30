package defpackage;

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class nf8 implements Runnable {
    public final byte a;
    public final pf8 b;

    public nf8(pf8 pf8Var, byte b) {
        this.a = b;
        this.b = pf8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pf8 pf8Var = this.b;
        switch (b) {
            case 0:
                ne8 ne8Var = pf8Var.a;
                RadialProgressView radialProgressView = ne8Var.n;
                a8 a8Var = ne8Var.r;
                radialProgressView.setVisibility(4);
                if (ne8Var.G) {
                    ne8Var.G = false;
                    ne8Var.setPlaybackSpeed(ne8Var.F);
                }
                a8Var.setEnabled(true);
                a8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = ne8Var.b;
                if (photoViewer != null) {
                    photoViewer.s();
                    return;
                }
                return;
            default:
                pf8Var.a.h.setVisibility(4);
                return;
        }
    }
}
