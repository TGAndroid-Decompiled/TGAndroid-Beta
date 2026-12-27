package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ks5 extends AnimatorListenerAdapter {
    public final byte a;
    public final os5 b;

    public ks5(os5 os5Var, byte b) {
        this.a = b;
        this.b = os5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        os5 os5Var = this.b;
        switch (b) {
            case 0:
                os5Var.d = null;
                lb5 lb5Var = new lb5(this, (byte) 20);
                os5Var.e = lb5Var;
                an.i3(lb5Var, os5Var.w);
                return;
            default:
                os5Var.setVisibility(4);
                os5Var.c = null;
                os5Var.d = null;
                return;
        }
    }
}
