package defpackage;

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class lu8 implements Runnable {
    public final byte a;
    public final nu8 b;

    public lu8(nu8 nu8Var, byte b) {
        this.a = b;
        this.b = nu8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nu8 nu8Var = this.b;
        switch (b) {
            case 0:
                lt8 lt8Var = nu8Var.a;
                RadialProgressView radialProgressView = lt8Var.n;
                c8 c8Var = lt8Var.r;
                radialProgressView.setVisibility(4);
                if (lt8Var.J) {
                    lt8Var.J = false;
                    lt8Var.setPlaybackSpeed(lt8Var.I);
                }
                c8Var.setEnabled(true);
                c8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = lt8Var.b;
                if (photoViewer != null) {
                    photoViewer.u();
                    return;
                }
                return;
            default:
                nu8Var.a.h.setVisibility(4);
                return;
        }
    }
}
