package defpackage;

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class gm8 implements Runnable {
    public final byte a;
    public final im8 b;

    public gm8(im8 im8Var, byte b) {
        this.a = b;
        this.b = im8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        im8 im8Var = this.b;
        switch (b) {
            case 0:
                fl8 fl8Var = im8Var.a;
                RadialProgressView radialProgressView = fl8Var.n;
                c8 c8Var = fl8Var.r;
                radialProgressView.setVisibility(4);
                if (fl8Var.G) {
                    fl8Var.G = false;
                    fl8Var.setPlaybackSpeed(fl8Var.F);
                }
                c8Var.setEnabled(true);
                c8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = fl8Var.b;
                if (photoViewer != null) {
                    photoViewer.s();
                    return;
                }
                return;
            default:
                im8Var.a.h.setVisibility(4);
                return;
        }
    }
}
