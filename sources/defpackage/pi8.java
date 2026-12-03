package defpackage;

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class pi8 implements Runnable {
    public final byte a;
    public final ri8 b;

    public pi8(ri8 ri8Var, byte b) {
        this.a = b;
        this.b = ri8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ri8 ri8Var = this.b;
        switch (b) {
            case 0:
                ph8 ph8Var = ri8Var.a;
                RadialProgressView radialProgressView = ph8Var.n;
                a8 a8Var = ph8Var.r;
                radialProgressView.setVisibility(4);
                if (ph8Var.G) {
                    ph8Var.G = false;
                    ph8Var.setPlaybackSpeed(ph8Var.F);
                }
                a8Var.setEnabled(true);
                a8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = ph8Var.b;
                if (photoViewer != null) {
                    photoViewer.s();
                    return;
                }
                return;
            default:
                ri8Var.a.h.setVisibility(4);
                return;
        }
    }
}
