package defpackage;

import android.animation.AnimatorSet;
import android.widget.FrameLayout;
public final class lq1 implements Runnable {
    public final byte a;
    public final hw1 b;

    public lq1(hw1 hw1Var, byte b) {
        this.a = b;
        this.b = hw1Var;
    }

    @Override
    public final void run() {
        d12 d12Var;
        FrameLayout frameLayout;
        byte b = this.a;
        hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                if (hw1Var.d3 == this && (d12Var = hw1Var.b1) != null && (frameLayout = hw1Var.c3) != null) {
                    d12Var.j(frameLayout, false, true);
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet = hw1Var.ya;
                if (animatorSet != null && !animatorSet.isRunning()) {
                    hw1Var.ya.start();
                    return;
                }
                return;
        }
    }
}
