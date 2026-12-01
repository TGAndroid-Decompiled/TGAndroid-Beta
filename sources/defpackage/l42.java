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
                rm4 rm4Var = m42Var.b;
                rm4Var.setAlpha(1.0f);
                kc9.w0(rm4Var);
                ((o42) m42Var.d).Y.K.removeView(rm4Var);
                return;
        }
    }

    public l42(m42 m42Var, kc9 kc9Var) {
        this.b = m42Var;
    }
}
