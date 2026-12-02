package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class lj8 extends AnimatorListenerAdapter {
    public final byte a;
    public final mj8 b;

    public lj8(mj8 mj8Var, byte b) {
        this.a = b;
        this.b = mj8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mj8 mj8Var = this.b;
        switch (b) {
            case 0:
                mj8Var.h = false;
                mj8Var.a = mj8Var.c;
                mj8Var.invalidate();
                int i = mj8Var.K;
                if (i >= 0) {
                    mj8Var.b(i);
                    mj8Var.K = -1;
                    return;
                }
                return;
            default:
                mj8Var.n = false;
                mj8Var.h = false;
                mj8Var.invalidate();
                int i2 = mj8Var.K;
                if (i2 >= 0) {
                    mj8Var.b(i2);
                    mj8Var.K = -1;
                }
                mj8Var.a();
                return;
        }
    }
}
