package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class pp4 extends AnimatorListenerAdapter {
    public final byte a;
    public final tp4 b;

    public pp4(tp4 tp4Var, byte b) {
        this.a = b;
        this.b = tp4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                dv7.f(njc.t0).d(new ok4(this, (byte) 9));
                return;
            default:
                dv7.f(njc.t0).d(new ok4(this, (byte) 10));
                return;
        }
    }
}
