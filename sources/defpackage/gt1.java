package defpackage;

import android.animation.AnimatorSet;
import android.widget.FrameLayout;
public final class gt1 implements Runnable {
    public final byte a;
    public final kw1 b;

    public gt1(kw1 kw1Var, byte b) {
        this.a = b;
        this.b = kw1Var;
    }

    @Override
    public final void run() {
        g12 g12Var;
        FrameLayout frameLayout;
        byte b = this.a;
        kw1 kw1Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = kw1Var.ua;
                if (animatorSet != null && !animatorSet.isRunning()) {
                    kw1Var.ua.start();
                    return;
                }
                return;
            default:
                if (kw1Var.d3 == this && (g12Var = kw1Var.b1) != null && (frameLayout = kw1Var.c3) != null) {
                    g12Var.j(frameLayout, false, true);
                    return;
                }
                return;
        }
    }
}
