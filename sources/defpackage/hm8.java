package defpackage;

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class hm8 implements Runnable {
    public final byte a;
    public final jm8 b;

    public hm8(jm8 jm8Var, byte b) {
        this.a = b;
        this.b = jm8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jm8 jm8Var = this.b;
        switch (b) {
            case 0:
                gl8 gl8Var = jm8Var.a;
                RadialProgressView radialProgressView = gl8Var.n;
                c8 c8Var = gl8Var.r;
                radialProgressView.setVisibility(4);
                if (gl8Var.G) {
                    gl8Var.G = false;
                    gl8Var.setPlaybackSpeed(gl8Var.F);
                }
                c8Var.setEnabled(true);
                c8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = gl8Var.b;
                if (photoViewer != null) {
                    photoViewer.s();
                    return;
                }
                return;
            default:
                jm8Var.a.h.setVisibility(4);
                return;
        }
    }
}
