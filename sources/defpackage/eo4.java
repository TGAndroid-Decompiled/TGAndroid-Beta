package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class eo4 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final g62 b;

    public eo4(g62 g62Var) {
        this.b = g62Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        g62 g62Var = this.b;
        switch (b) {
            case 0:
                ((po4) g62Var.d).p0.e();
                return;
            default:
                js4 js4Var = g62Var.b;
                js4Var.setAlpha(1.0f);
                nn9.w0(js4Var);
                ((po4) g62Var.d).b.removeView(js4Var);
                return;
        }
    }

    public eo4(g62 g62Var, nn9 nn9Var) {
        this.b = g62Var;
    }
}
