package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jj4 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final a52 b;

    public jj4(a52 a52Var) {
        this.b = a52Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a52 a52Var = this.b;
        switch (b) {
            case 0:
                ((uj4) a52Var.d).m0.e();
                return;
            default:
                mn4 mn4Var = a52Var.b;
                mn4Var.setAlpha(1.0f);
                ad9.w0(mn4Var);
                ((uj4) a52Var.d).b.removeView(mn4Var);
                return;
        }
    }

    public jj4(a52 a52Var, ad9 ad9Var) {
        this.b = a52Var;
    }
}
