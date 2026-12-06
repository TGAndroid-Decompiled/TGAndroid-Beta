package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jp4 extends AnimatorListenerAdapter {
    public final byte a;
    public final np4 b;

    public jp4(np4 np4Var, byte b) {
        this.a = b;
        this.b = np4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                yt7.f(uic.t0).d(new sk4(this, (byte) 7));
                return;
            default:
                yt7.f(uic.t0).d(new sk4(this, (byte) 8));
                return;
        }
    }
}
