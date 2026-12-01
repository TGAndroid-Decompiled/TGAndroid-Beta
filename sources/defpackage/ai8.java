package defpackage;

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class ai8 implements Runnable {
    public final byte a;
    public final ci8 b;

    public ai8(ci8 ci8Var, byte b) {
        this.a = b;
        this.b = ci8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ci8 ci8Var = this.b;
        switch (b) {
            case 0:
                ah8 ah8Var = ci8Var.a;
                RadialProgressView radialProgressView = ah8Var.n;
                a8 a8Var = ah8Var.r;
                radialProgressView.setVisibility(4);
                if (ah8Var.G) {
                    ah8Var.G = false;
                    ah8Var.setPlaybackSpeed(ah8Var.F);
                }
                a8Var.setEnabled(true);
                a8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = ah8Var.b;
                if (photoViewer != null) {
                    photoViewer.s();
                    return;
                }
                return;
            default:
                ci8Var.a.h.setVisibility(4);
                return;
        }
    }
}
