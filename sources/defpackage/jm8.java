package defpackage;

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class jm8 implements Runnable {
    public final byte a;
    public final lm8 b;

    public jm8(lm8 lm8Var, byte b) {
        this.a = b;
        this.b = lm8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lm8 lm8Var = this.b;
        switch (b) {
            case 0:
                jl8 jl8Var = lm8Var.a;
                RadialProgressView radialProgressView = jl8Var.n;
                c8 c8Var = jl8Var.r;
                radialProgressView.setVisibility(4);
                if (jl8Var.G) {
                    jl8Var.G = false;
                    jl8Var.setPlaybackSpeed(jl8Var.F);
                }
                c8Var.setEnabled(true);
                c8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = jl8Var.b;
                if (photoViewer != null) {
                    photoViewer.s();
                    return;
                }
                return;
            default:
                lm8Var.a.h.setVisibility(4);
                return;
        }
    }
}
