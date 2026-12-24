package defpackage;

import android.animation.AnimatorSet;
import android.widget.FrameLayout;
public final class hq1 implements Runnable {
    public final byte a;
    public final zv1 b;

    public hq1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override
    public final void run() {
        w02 w02Var;
        FrameLayout frameLayout;
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                if (zv1Var.e3 == this && (w02Var = zv1Var.c1) != null && (frameLayout = zv1Var.d3) != null) {
                    w02Var.j(frameLayout, false, true);
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet = zv1Var.za;
                if (animatorSet != null && !animatorSet.isRunning()) {
                    zv1Var.za.start();
                    return;
                }
                return;
        }
    }
}
