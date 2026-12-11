package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class np4 extends AnimatorListenerAdapter {
    public final byte a;
    public final rp4 b;

    public np4(rp4 rp4Var, byte b) {
        this.a = b;
        this.b = rp4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                ru7.f(djc.t0).d(new wk4(this, (byte) 7));
                return;
            default:
                ru7.f(djc.t0).d(new wk4(this, (byte) 8));
                return;
        }
    }
}
