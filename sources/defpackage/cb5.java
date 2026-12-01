package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class cb5 extends AnimatorListenerAdapter {
    public final byte a;
    public final ld5 b;
    public final jc5 c;

    public cb5(jc5 jc5Var, ld5 ld5Var, byte b) {
        this.a = b;
        this.c = jc5Var;
        this.b = ld5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jc5 jc5Var = this.c;
        ld5 ld5Var = this.b;
        switch (b) {
            case 0:
                if (ld5Var.getParent() != null) {
                    jc5Var.b.removeView(ld5Var);
                    return;
                }
                return;
            default:
                if (ld5Var.getParent() != null) {
                    jc5Var.b.removeView(ld5Var);
                    return;
                }
                return;
        }
    }
}
