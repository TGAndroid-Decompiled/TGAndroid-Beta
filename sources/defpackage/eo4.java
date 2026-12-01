package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class eo4 extends AnimatorListenerAdapter {
    public final byte a;
    public final io4 b;

    public eo4(io4 io4Var, byte b) {
        this.a = b;
        this.b = io4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                or7.f(dgc.t0).d(new lj4(this, (byte) 7));
                return;
            default:
                or7.f(dgc.t0).d(new lj4(this, (byte) 8));
                return;
        }
    }
}
