package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class in4 extends AnimatorListenerAdapter {
    public final byte a;
    public final mn4 b;

    public in4(mn4 mn4Var, byte b) {
        this.a = b;
        this.b = mn4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                op7.f(aec.t0).d(new qi4(this, (byte) 7));
                return;
            default:
                op7.f(aec.t0).d(new qi4(this, (byte) 8));
                return;
        }
    }
}
