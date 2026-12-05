package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ut4 extends AnimatorListenerAdapter {
    public final byte a;
    public final vt4 b;

    public ut4(vt4 vt4Var, byte b) {
        this.a = b;
        this.b = vt4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vt4 vt4Var = this.b;
        switch (b) {
            case 0:
                rt7.f(vt4Var.r.a).j(vt4Var.f);
                vt4Var.requestLayout();
                return;
            default:
                vt4Var.d = null;
                vt4Var.a = null;
                vt4Var.b = false;
                return;
        }
    }
}
