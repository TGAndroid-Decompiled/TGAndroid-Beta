package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class bb5 extends AnimatorListenerAdapter {
    public final byte a;
    public final kd5 b;
    public final jc5 c;

    public bb5(jc5 jc5Var, kd5 kd5Var, byte b) {
        this.a = b;
        this.c = jc5Var;
        this.b = kd5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jc5 jc5Var = this.c;
        kd5 kd5Var = this.b;
        switch (b) {
            case 0:
                if (kd5Var.getParent() != null) {
                    jc5Var.b.removeView(kd5Var);
                    return;
                }
                return;
            default:
                if (kd5Var.getParent() != null) {
                    jc5Var.b.removeView(kd5Var);
                    return;
                }
                return;
        }
    }
}
