package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class aq4 extends AnimatorListenerAdapter {
    public final byte a;
    public final eq4 b;

    public aq4(eq4 eq4Var, byte b) {
        this.a = b;
        this.b = eq4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                ov7.f(wkc.t0).d(new il4(this, (byte) 7));
                return;
            default:
                ov7.f(wkc.t0).d(new il4(this, (byte) 8));
                return;
        }
    }
}
