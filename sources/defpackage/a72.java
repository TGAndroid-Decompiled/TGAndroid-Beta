package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class a72 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final b72 b;

    public a72(b72 b72Var) {
        this.b = b72Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        b72 b72Var = this.b;
        switch (b) {
            case 0:
                ((d72) b72Var.d).Y.e();
                return;
            default:
                nt4 nt4Var = b72Var.b;
                nt4Var.setAlpha(1.0f);
                go9.w0(nt4Var);
                ((d72) b72Var.d).b0.N.removeView(nt4Var);
                return;
        }
    }

    public a72(b72 b72Var, go9 go9Var) {
        this.b = b72Var;
    }
}
