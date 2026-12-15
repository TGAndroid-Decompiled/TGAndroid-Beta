package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class cq4 extends AnimatorListenerAdapter {
    public final byte a;
    public final gq4 b;

    public cq4(gq4 gq4Var, byte b) {
        this.a = b;
        this.b = gq4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                rv7.f(dlc.t0).d(new kl4(this, (byte) 7));
                return;
            default:
                rv7.f(dlc.t0).d(new kl4(this, (byte) 8));
                return;
        }
    }
}
