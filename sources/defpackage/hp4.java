package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class hp4 extends AnimatorListenerAdapter {
    public final byte a;
    public final lp4 b;

    public hp4(lp4 lp4Var, byte b) {
        this.a = b;
        this.b = lp4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                rt7.f(nic.t0).d(new qk4(this, (byte) 7));
                return;
            default:
                rt7.f(nic.t0).d(new qk4(this, (byte) 8));
                return;
        }
    }
}
