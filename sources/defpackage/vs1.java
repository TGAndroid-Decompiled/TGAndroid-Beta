package defpackage;

import android.animation.AnimatorSet;
import android.widget.FrameLayout;
public final class vs1 implements Runnable {
    public final byte a;
    public final zv1 b;

    public vs1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override
    public final void run() {
        v02 v02Var;
        FrameLayout frameLayout;
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = zv1Var.ta;
                if (animatorSet != null && !animatorSet.isRunning()) {
                    zv1Var.ta.start();
                    return;
                }
                return;
            default:
                if (zv1Var.d3 == this && (v02Var = zv1Var.b1) != null && (frameLayout = zv1Var.c3) != null) {
                    v02Var.j(frameLayout, false, true);
                    return;
                }
                return;
        }
    }
}
