package defpackage;

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class lt8 implements Runnable {
    public final byte a;
    public final nt8 b;

    public lt8(nt8 nt8Var, byte b) {
        this.a = b;
        this.b = nt8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nt8 nt8Var = this.b;
        switch (b) {
            case 0:
                ls8 ls8Var = nt8Var.a;
                RadialProgressView radialProgressView = ls8Var.n;
                c8 c8Var = ls8Var.r;
                radialProgressView.setVisibility(4);
                if (ls8Var.J) {
                    ls8Var.J = false;
                    ls8Var.setPlaybackSpeed(ls8Var.I);
                }
                c8Var.setEnabled(true);
                c8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = ls8Var.b;
                if (photoViewer != null) {
                    photoViewer.u();
                    return;
                }
                return;
            default:
                nt8Var.a.h.setVisibility(4);
                return;
        }
    }
}
