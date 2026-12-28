package defpackage;

import android.animation.AnimatorSet;
import android.widget.FrameLayout;
public final class oq1 implements Runnable {
    public final byte a;
    public final yv1 b;

    public oq1(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    @Override
    public final void run() {
        a12 a12Var;
        FrameLayout frameLayout;
        byte b = this.a;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                if (yv1Var.h3 == this && (a12Var = yv1Var.f1) != null && (frameLayout = yv1Var.g3) != null) {
                    a12Var.j(frameLayout, false, true);
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet = yv1Var.Ea;
                if (animatorSet != null && !animatorSet.isRunning()) {
                    yv1Var.Ea.start();
                    return;
                }
                return;
        }
    }
}
