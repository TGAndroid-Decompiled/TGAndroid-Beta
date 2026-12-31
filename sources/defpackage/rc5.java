package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class rc5 extends AnimatorListenerAdapter {
    public final byte a;
    public final qe5 b;
    public final rd5 c;

    public rc5(rd5 rd5Var, qe5 qe5Var, byte b) {
        this.a = b;
        this.c = rd5Var;
        this.b = qe5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rd5 rd5Var = this.c;
        qe5 qe5Var = this.b;
        switch (b) {
            case 0:
                if (qe5Var.getParent() != null) {
                    rd5Var.b.removeView(qe5Var);
                    return;
                }
                return;
            default:
                if (qe5Var.getParent() != null) {
                    rd5Var.b.removeView(qe5Var);
                    return;
                }
                return;
        }
    }
}
