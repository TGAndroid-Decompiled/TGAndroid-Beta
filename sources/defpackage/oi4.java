package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class oi4 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final m42 b;

    public oi4(m42 m42Var) {
        this.b = m42Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        m42 m42Var = this.b;
        switch (b) {
            case 0:
                ((zi4) m42Var.d).m0.e();
                return;
            default:
                rm4 rm4Var = m42Var.b;
                rm4Var.setAlpha(1.0f);
                gc9.w0(rm4Var);
                ((zi4) m42Var.d).b.removeView(rm4Var);
                return;
        }
    }

    public oi4(m42 m42Var, gc9 gc9Var) {
        this.b = m42Var;
    }
}
