package defpackage;

import android.animation.AnimatorSet;
import android.widget.FrameLayout;
public final class is1 implements Runnable {
    public final byte a;
    public final ov1 b;

    public is1(ov1 ov1Var, byte b) {
        this.a = b;
        this.b = ov1Var;
    }

    @Override
    public final void run() {
        k02 k02Var;
        FrameLayout frameLayout;
        byte b = this.a;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = ov1Var.ua;
                if (animatorSet != null && !animatorSet.isRunning()) {
                    ov1Var.ua.start();
                    return;
                }
                return;
            default:
                if (ov1Var.d3 == this && (k02Var = ov1Var.b1) != null && (frameLayout = ov1Var.c3) != null) {
                    k02Var.j(frameLayout, false, true);
                    return;
                }
                return;
        }
    }
}
