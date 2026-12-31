package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class p38 extends AnimatorListenerAdapter {
    public final byte a;
    public final q38 b;

    public p38(q38 q38Var, byte b) {
        this.a = b;
        this.b = q38Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        q38 q38Var = this.b;
        switch (b) {
            case 0:
                q38Var.K = null;
                q38Var.f.f(new sr7(this, (byte) 10));
                return;
            default:
                q38Var.f.f(new sr7(this, (byte) 11));
                return;
        }
    }
}
