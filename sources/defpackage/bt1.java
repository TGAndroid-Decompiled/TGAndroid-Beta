package defpackage;

import android.animation.AnimatorSet;
import android.widget.FrameLayout;
public final class bt1 implements Runnable {
    public final byte a;
    public final gw1 b;

    public bt1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override
    public final void run() {
        c12 c12Var;
        FrameLayout frameLayout;
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = gw1Var.ua;
                if (animatorSet != null && !animatorSet.isRunning()) {
                    gw1Var.ua.start();
                    return;
                }
                return;
            default:
                if (gw1Var.d3 == this && (c12Var = gw1Var.b1) != null && (frameLayout = gw1Var.c3) != null) {
                    c12Var.j(frameLayout, false, true);
                    return;
                }
                return;
        }
    }
}
