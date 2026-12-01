package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fo4 extends AnimatorListenerAdapter {
    public final byte a;
    public final jo4 b;

    public fo4(jo4 jo4Var, byte b) {
        this.a = b;
        this.b = jo4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                nr7.f(bgc.t0).d(new ql4(this, (byte) 5));
                return;
            default:
                nr7.f(bgc.t0).d(new ql4(this, (byte) 6));
                return;
        }
    }
}
