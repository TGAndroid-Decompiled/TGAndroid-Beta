package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class b68 extends AnimatorListenerAdapter {
    public final byte a;
    public final c68 b;

    public b68(c68 c68Var, byte b) {
        this.a = b;
        this.b = c68Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        c68 c68Var = this.b;
        switch (b) {
            case 0:
                c68Var.K = null;
                c68Var.f.f(new j38(this, (byte) 1));
                return;
            default:
                c68Var.f.f(new j38(this, (byte) 2));
                return;
        }
    }
}
