package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class hd8 extends AnimatorListenerAdapter {
    public final byte a;
    public final jd8 b;

    public hd8(jd8 jd8Var, byte b) {
        this.a = b;
        this.b = jd8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jd8 jd8Var = this.b;
        switch (b) {
            case 0:
                jd8Var.s = null;
                return;
            default:
                jd8Var.w = null;
                return;
        }
    }
}
