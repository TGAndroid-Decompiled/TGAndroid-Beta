package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class q08 extends AnimatorListenerAdapter {
    public final byte a;
    public final r08 b;

    public q08(r08 r08Var, byte b) {
        this.a = b;
        this.b = r08Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        r08 r08Var = this.b;
        switch (b) {
            case 0:
                r08Var.K = null;
                r08Var.f.f(new qg7(this, (byte) 19));
                return;
            default:
                r08Var.f.f(new qg7(this, (byte) 20));
                return;
        }
    }
}
