package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qu4 extends AnimatorListenerAdapter {
    public final byte a;
    public final ru4 b;

    public qu4(ru4 ru4Var, byte b) {
        this.a = b;
        this.b = ru4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ru4 ru4Var = this.b;
        switch (b) {
            case 0:
                rv7.f(ru4Var.r.a).j(ru4Var.f);
                ru4Var.requestLayout();
                return;
            default:
                ru4Var.d = null;
                ru4Var.a = null;
                ru4Var.b = false;
                return;
        }
    }
}
