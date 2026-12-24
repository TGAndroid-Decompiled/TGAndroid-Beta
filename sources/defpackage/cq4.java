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
                xw7.f(znc.t0).d(new mn4(this, (byte) 5));
                return;
            default:
                xw7.f(znc.t0).d(new mn4(this, (byte) 6));
                return;
        }
    }
}
