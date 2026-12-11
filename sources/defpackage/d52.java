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
                ao4 ao4Var = e52Var.b;
                ao4Var.setAlpha(1.0f);
                kf9.w0(ao4Var);
                ((g52) e52Var.d).Y.K.removeView(ao4Var);
                return;
        }
    }

    public d52(e52 e52Var, kf9 kf9Var) {
        this.b = e52Var;
    }
}
