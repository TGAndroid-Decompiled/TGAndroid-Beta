package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class f62 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final g62 b;

    public f62(g62 g62Var) {
        this.b = g62Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        g62 g62Var = this.b;
        switch (b) {
            case 0:
                ((i62) g62Var.d).Y.e();
                return;
            default:
                js4 js4Var = g62Var.b;
                js4Var.setAlpha(1.0f);
                nn9.w0(js4Var);
                ((i62) g62Var.d).b0.N.removeView(js4Var);
                return;
        }
    }

    public f62(g62 g62Var, nn9 nn9Var) {
        this.b = g62Var;
    }
}
