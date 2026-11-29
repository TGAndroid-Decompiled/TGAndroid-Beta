package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class r42 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final s42 b;

    public r42(s42 s42Var) {
        this.b = s42Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        s42 s42Var = this.b;
        switch (b) {
            case 0:
                ((u42) s42Var.d).V.e();
                return;
            default:
                xl4 xl4Var = s42Var.b;
                xl4Var.setAlpha(1.0f);
                ia9.w0(xl4Var);
                ((u42) s42Var.d).Y.r.removeView(xl4Var);
                return;
        }
    }

    public r42(s42 s42Var, ia9 ia9Var) {
        this.b = s42Var;
    }
}
