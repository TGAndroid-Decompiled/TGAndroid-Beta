package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class hn4 extends AnimatorListenerAdapter {
    public final byte a;
    public final ln4 b;

    public hn4(ln4 ln4Var, byte b) {
        this.a = b;
        this.b = ln4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                lq7.f(wec.t0).d(new qm4(this, (byte) 4));
                return;
            default:
                lq7.f(wec.t0).d(new qm4(this, (byte) 5));
                return;
        }
    }
}
