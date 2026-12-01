package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class l42 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final m42 b;

    public l42(m42 m42Var) {
        this.b = m42Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        m42 m42Var = this.b;
        switch (b) {
            case 0:
                ((o42) m42Var.d).V.e();
                return;
            default:
                sm4 sm4Var = m42Var.b;
                sm4Var.setAlpha(1.0f);
                jc9.w0(sm4Var);
                ((o42) m42Var.d).Y.K.removeView(sm4Var);
                return;
        }
    }

    public l42(m42 m42Var, jc9 jc9Var) {
        this.b = m42Var;
    }
}
