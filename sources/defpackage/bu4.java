package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class bu4 extends AnimatorListenerAdapter {
    public final byte a;
    public final cu4 b;

    public bu4(cu4 cu4Var, byte b) {
        this.a = b;
        this.b = cu4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        cu4 cu4Var = this.b;
        switch (b) {
            case 0:
                ru7.f(cu4Var.r.a).j(cu4Var.f);
                cu4Var.requestLayout();
                return;
            default:
                cu4Var.d = null;
                cu4Var.a = null;
                cu4Var.b = false;
                return;
        }
    }
}
