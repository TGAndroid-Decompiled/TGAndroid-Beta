package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class af5 extends AnimatorListenerAdapter {
    public final byte a;
    public final jh5 b;
    public final jg5 c;

    public af5(jg5 jg5Var, jh5 jh5Var, byte b) {
        this.a = b;
        this.c = jg5Var;
        this.b = jh5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jg5 jg5Var = this.c;
        jh5 jh5Var = this.b;
        switch (b) {
            case 0:
                if (jh5Var.getParent() != null) {
                    jg5Var.b.removeView(jh5Var);
                    return;
                }
                return;
            default:
                if (jh5Var.getParent() != null) {
                    jg5Var.b.removeView(jh5Var);
                    return;
                }
                return;
        }
    }
}
