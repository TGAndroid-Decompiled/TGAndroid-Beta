package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ma6 extends AnimatorListenerAdapter {
    public final byte a;
    public final na6 b;
    public final oa6 c;

    public ma6(oa6 oa6Var, na6 na6Var, byte b) {
        this.a = b;
        this.c = oa6Var;
        this.b = na6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        oa6 oa6Var = this.c;
        na6 na6Var = this.b;
        switch (b) {
            case 0:
                na6Var.f = null;
                oa6Var.a();
                return;
            default:
                na6Var.f = null;
                oa6Var.a();
                return;
        }
    }
}
