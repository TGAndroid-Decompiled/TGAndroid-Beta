package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class hj5 extends AnimatorListenerAdapter {
    public final byte a;
    public final lj5 b;

    public hj5(lj5 lj5Var, byte b) {
        this.a = b;
        this.b = lj5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lj5 lj5Var = this.b;
        switch (b) {
            case 0:
                lj5Var.d = null;
                tb5 tb5Var = new tb5(this, (byte) 11);
                lj5Var.e = tb5Var;
                gl.e3(tb5Var, lj5Var.w);
                return;
            default:
                lj5Var.setVisibility(4);
                lj5Var.c = null;
                lj5Var.d = null;
                return;
        }
    }
}
