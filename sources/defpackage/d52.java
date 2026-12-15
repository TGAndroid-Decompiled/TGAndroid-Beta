package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class d52 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final e52 b;

    public d52(e52 e52Var) {
        this.b = e52Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        e52 e52Var = this.b;
        switch (b) {
            case 0:
                ((g52) e52Var.d).V.e();
                return;
            default:
                ro4 ro4Var = e52Var.b;
                ro4Var.setAlpha(1.0f);
                qg9.w0(ro4Var);
                ((g52) e52Var.d).Y.K.removeView(ro4Var);
                return;
        }
    }

    public d52(e52 e52Var, qg9 qg9Var) {
        this.b = e52Var;
    }
}
