package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class dp4 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final w62 b;

    public dp4(w62 w62Var) {
        this.b = w62Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        w62 w62Var = this.b;
        switch (b) {
            case 0:
                ((op4) w62Var.d).p0.e();
                return;
            default:
                it4 it4Var = w62Var.b;
                it4Var.setAlpha(1.0f);
                ap9.w0(it4Var);
                ((op4) w62Var.d).b.removeView(it4Var);
                return;
        }
    }

    public dp4(w62 w62Var, ap9 ap9Var) {
        this.b = w62Var;
    }
}
