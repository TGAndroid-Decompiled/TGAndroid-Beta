package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class rc8 extends AnimatorListenerAdapter {
    public final byte a;
    public final sc8 b;

    public rc8(sc8 sc8Var, byte b) {
        this.a = b;
        this.b = sc8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sc8 sc8Var = this.b;
        switch (b) {
            case 0:
                sc8Var.K = null;
                sc8Var.f.f(new p88(this, (byte) 3));
                return;
            default:
                sc8Var.f.f(new p88(this, (byte) 4));
                return;
        }
    }
}
