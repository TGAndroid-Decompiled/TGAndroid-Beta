package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ij4 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final z42 b;

    public ij4(z42 z42Var) {
        this.b = z42Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z42 z42Var = this.b;
        switch (b) {
            case 0:
                ((tj4) z42Var.d).m0.e();
                return;
            default:
                kn4 kn4Var = z42Var.b;
                kn4Var.setAlpha(1.0f);
                zc9.w0(kn4Var);
                ((tj4) z42Var.d).b.removeView(kn4Var);
                return;
        }
    }

    public ij4(z42 z42Var, zc9 zc9Var) {
        this.b = z42Var;
    }
}
