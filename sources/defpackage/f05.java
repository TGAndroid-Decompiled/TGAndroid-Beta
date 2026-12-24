package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class f05 extends AnimatorListenerAdapter {
    public final byte a;
    public final g05 b;

    public f05(g05 g05Var, byte b) {
        this.a = b;
        this.b = g05Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        g05 g05Var = this.b;
        switch (b) {
            case 0:
                int[] iArr = g05Var.Q;
                g05Var.P = iArr;
                g05Var.R = 0.0f;
                g05Var.c(iArr, 0);
                if (g05Var.isAttachedToWindow()) {
                    cn.h3(g05Var.U, 2000L);
                    return;
                }
                return;
            default:
                g05Var.c0 = 1.0f;
                g05Var.invalidate();
                return;
        }
    }
}
