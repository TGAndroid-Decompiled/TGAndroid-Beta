package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class tj5 extends AnimatorListenerAdapter {
    public final byte a;
    public final xj5 b;

    public tj5(xj5 xj5Var, byte b) {
        this.a = b;
        this.b = xj5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xj5 xj5Var = this.b;
        switch (b) {
            case 0:
                xj5Var.d = null;
                u65 u65Var = new u65(this, (byte) 19);
                xj5Var.e = u65Var;
                pm.i3(u65Var, xj5Var.w);
                return;
            default:
                xj5Var.setVisibility(4);
                xj5Var.c = null;
                xj5Var.d = null;
                return;
        }
    }
}
