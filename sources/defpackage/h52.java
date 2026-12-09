package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class h52 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final i52 b;

    public h52(i52 i52Var) {
        this.b = i52Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        i52 i52Var = this.b;
        switch (b) {
            case 0:
                ((k52) i52Var.d).V.e();
                return;
            default:
                bo4 bo4Var = i52Var.b;
                bo4Var.setAlpha(1.0f);
                tf9.w0(bo4Var);
                ((k52) i52Var.d).Y.K.removeView(bo4Var);
                return;
        }
    }

    public h52(i52 i52Var, tf9 tf9Var) {
        this.b = i52Var;
    }
}
