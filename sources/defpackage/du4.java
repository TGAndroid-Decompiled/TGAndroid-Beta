package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class du4 extends AnimatorListenerAdapter {
    public final byte a;
    public final eu4 b;

    public du4(eu4 eu4Var, byte b) {
        this.a = b;
        this.b = eu4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        eu4 eu4Var = this.b;
        switch (b) {
            case 0:
                dv7.f(eu4Var.r.a).j(eu4Var.f);
                eu4Var.requestLayout();
                return;
            default:
                eu4Var.d = null;
                eu4Var.a = null;
                eu4Var.b = false;
                return;
        }
    }
}
