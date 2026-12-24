package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class c72 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final d72 b;

    public c72(d72 d72Var) {
        this.b = d72Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        d72 d72Var = this.b;
        switch (b) {
            case 0:
                ((f72) d72Var.d).Y.e();
                return;
            default:
                pt4 pt4Var = d72Var.b;
                pt4Var.setAlpha(1.0f);
                gp9.w0(pt4Var);
                ((f72) d72Var.d).b0.N.removeView(pt4Var);
                return;
        }
    }

    public c72(d72 d72Var, gp9 gp9Var) {
        this.b = d72Var;
    }
}
