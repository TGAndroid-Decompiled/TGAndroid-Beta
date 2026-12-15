package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class dq4 extends AnimatorListenerAdapter {
    public final byte a;
    public final hq4 b;

    public dq4(hq4 hq4Var, byte b) {
        this.a = b;
        this.b = hq4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                uv7.f(ilc.t0).d(new ll4(this, (byte) 7));
                return;
            default:
                uv7.f(ilc.t0).d(new ll4(this, (byte) 8));
                return;
        }
    }
}
