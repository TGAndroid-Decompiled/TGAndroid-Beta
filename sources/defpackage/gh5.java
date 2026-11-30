package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class gh5 extends AnimatorListenerAdapter {
    public final byte a;
    public final kh5 b;

    public gh5(kh5 kh5Var, byte b) {
        this.a = b;
        this.b = kh5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kh5 kh5Var = this.b;
        switch (b) {
            case 0:
                kh5Var.d = null;
                ib5 ib5Var = new ib5(this, (byte) 6);
                kh5Var.e = ib5Var;
                gl.e3(ib5Var, kh5Var.w);
                return;
            default:
                kh5Var.setVisibility(4);
                kh5Var.c = null;
                kh5Var.d = null;
                return;
        }
    }
}
