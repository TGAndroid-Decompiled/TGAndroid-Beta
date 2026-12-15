package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class a68 extends AnimatorListenerAdapter {
    public final byte a;
    public final b68 b;

    public a68(b68 b68Var, byte b) {
        this.a = b;
        this.b = b68Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        b68 b68Var = this.b;
        switch (b) {
            case 0:
                b68Var.K = null;
                b68Var.f.f(new i38(this, (byte) 1));
                return;
            default:
                b68Var.f.f(new i38(this, (byte) 2));
                return;
        }
    }
}
