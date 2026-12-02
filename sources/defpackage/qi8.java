package defpackage;

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class qi8 implements Runnable {
    public final byte a;
    public final si8 b;

    public qi8(si8 si8Var, byte b) {
        this.a = b;
        this.b = si8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        si8 si8Var = this.b;
        switch (b) {
            case 0:
                qh8 qh8Var = si8Var.a;
                RadialProgressView radialProgressView = qh8Var.n;
                a8 a8Var = qh8Var.r;
                radialProgressView.setVisibility(4);
                if (qh8Var.G) {
                    qh8Var.G = false;
                    qh8Var.setPlaybackSpeed(qh8Var.F);
                }
                a8Var.setEnabled(true);
                a8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = qh8Var.b;
                if (photoViewer != null) {
                    photoViewer.s();
                    return;
                }
                return;
            default:
                si8Var.a.h.setVisibility(4);
                return;
        }
    }
}
