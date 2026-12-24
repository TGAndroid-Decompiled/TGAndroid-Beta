package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ts5 extends AnimatorListenerAdapter {
    public final byte a;
    public final xs5 b;

    public ts5(xs5 xs5Var, byte b) {
        this.a = b;
        this.b = xs5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xs5 xs5Var = this.b;
        switch (b) {
            case 0:
                xs5Var.d = null;
                rb5 rb5Var = new rb5(this, (byte) 20);
                xs5Var.e = rb5Var;
                cn.h3(rb5Var, xs5Var.w);
                return;
            default:
                xs5Var.setVisibility(4);
                xs5Var.c = null;
                xs5Var.d = null;
                return;
        }
    }
}
