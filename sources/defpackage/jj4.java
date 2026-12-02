package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jj4 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final z42 b;

    public jj4(z42 z42Var) {
        this.b = z42Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z42 z42Var = this.b;
        switch (b) {
            case 0:
                ((uj4) z42Var.d).m0.e();
                return;
            default:
                ln4 ln4Var = z42Var.b;
                ln4Var.setAlpha(1.0f);
                ad9.w0(ln4Var);
                ((uj4) z42Var.d).b.removeView(ln4Var);
                return;
        }
    }

    public jj4(z42 z42Var, ad9 ad9Var) {
        this.b = z42Var;
    }
}
