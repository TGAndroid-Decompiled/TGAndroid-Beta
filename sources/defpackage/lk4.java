package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class lk4 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final e52 b;

    public lk4(e52 e52Var) {
        this.b = e52Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        e52 e52Var = this.b;
        switch (b) {
            case 0:
                ((wk4) e52Var.d).m0.e();
                return;
            default:
                oo4 oo4Var = e52Var.b;
                oo4Var.setAlpha(1.0f);
                mg9.w0(oo4Var);
                ((wk4) e52Var.d).b.removeView(oo4Var);
                return;
        }
    }

    public lk4(e52 e52Var, mg9 mg9Var) {
        this.b = e52Var;
    }
}
