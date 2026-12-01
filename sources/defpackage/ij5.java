package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ij5 extends AnimatorListenerAdapter {
    public final byte a;
    public final mj5 b;

    public ij5(mj5 mj5Var, byte b) {
        this.a = b;
        this.b = mj5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mj5 mj5Var = this.b;
        switch (b) {
            case 0:
                mj5Var.d = null;
                kc5 kc5Var = new kc5(this, (byte) 9);
                mj5Var.e = kc5Var;
                gl.e3(kc5Var, mj5Var.w);
                return;
            default:
                mj5Var.setVisibility(4);
                mj5Var.c = null;
                mj5Var.d = null;
                return;
        }
    }
}
