package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class d05 extends AnimatorListenerAdapter {
    public final byte a;
    public final e05 b;

    public d05(e05 e05Var, byte b) {
        this.a = b;
        this.b = e05Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        e05 e05Var = this.b;
        switch (b) {
            case 0:
                int[] iArr = e05Var.Q;
                e05Var.P = iArr;
                e05Var.R = 0.0f;
                e05Var.c(iArr, 0);
                if (e05Var.isAttachedToWindow()) {
                    cn.h3(e05Var.U, 2000L);
                    return;
                }
                return;
            default:
                e05Var.c0 = 1.0f;
                e05Var.invalidate();
                return;
        }
    }
}
