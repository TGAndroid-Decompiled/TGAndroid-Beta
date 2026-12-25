package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jp4 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final b72 b;

    public jp4(b72 b72Var) {
        this.b = b72Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        b72 b72Var = this.b;
        switch (b) {
            case 0:
                ((vp4) b72Var.d).p0.e();
                return;
            default:
                nt4 nt4Var = b72Var.b;
                nt4Var.setAlpha(1.0f);
                go9.w0(nt4Var);
                ((vp4) b72Var.d).b.removeView(nt4Var);
                return;
        }
    }

    public jp4(b72 b72Var, go9 go9Var) {
        this.b = b72Var;
    }
}
