package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class tj4 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final z42 b;

    public tj4(z42 z42Var) {
        this.b = z42Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z42 z42Var = this.b;
        switch (b) {
            case 0:
                ((ek4) z42Var.d).m0.e();
                return;
            default:
                vn4 vn4Var = z42Var.b;
                vn4Var.setAlpha(1.0f);
                fe9.w0(vn4Var);
                ((ek4) z42Var.d).b.removeView(vn4Var);
                return;
        }
    }

    public tj4(z42 z42Var, fe9 fe9Var) {
        this.b = z42Var;
    }
}
