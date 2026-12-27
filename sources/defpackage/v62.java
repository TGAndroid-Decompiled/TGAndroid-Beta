package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class v62 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final w62 b;

    public v62(w62 w62Var) {
        this.b = w62Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        w62 w62Var = this.b;
        switch (b) {
            case 0:
                ((y62) w62Var.d).Y.e();
                return;
            default:
                it4 it4Var = w62Var.b;
                it4Var.setAlpha(1.0f);
                ap9.w0(it4Var);
                ((y62) w62Var.d).b0.N.removeView(it4Var);
                return;
        }
    }

    public v62(w62 w62Var, ap9 ap9Var) {
        this.b = w62Var;
    }
}
