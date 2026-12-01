package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class u18 extends AnimatorListenerAdapter {
    public final byte a;
    public final v18 b;

    public u18(v18 v18Var, byte b) {
        this.a = b;
        this.b = v18Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        v18 v18Var = this.b;
        switch (b) {
            case 0:
                v18Var.K = null;
                v18Var.f.f(new gg7(this, (byte) 20));
                return;
            default:
                v18Var.f.f(new gg7(this, (byte) 21));
                return;
        }
    }
}
