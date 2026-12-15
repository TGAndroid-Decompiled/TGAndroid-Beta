package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class al5 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final bl5 c;

    public al5(bl5 bl5Var, boolean z, byte b) {
        this.a = b;
        this.c = bl5Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ow1 ow1Var;
        cv cvVar;
        byte b = this.a;
        float f = 0.0f;
        boolean z = this.b;
        bl5 bl5Var = this.c;
        switch (b) {
            case 0:
                if (z) {
                    f = 1.0f;
                }
                bl5Var.x = f;
                bl5Var.e.setTranslationY(f * bm.M(48.0f));
                bl5Var.e.setPadding(0, 0, 0, (int) (bl5Var.x * bm.M(48.0f)));
                return;
            default:
                if (z) {
                    f = 1.0f;
                }
                bl5Var.F = f;
                bl5Var.n.setScaleX(bm.U1(0.95f, 1.0f, f));
                bl5Var.n.setScaleY(bm.U1(0.95f, 1.0f, bl5Var.F));
                ss1 ss1Var = bl5Var.f;
                if (ss1Var != null && (ow1Var = ss1Var.a) != null && (cvVar = ow1Var.a4) != null) {
                    cvVar.setScaleX(bm.U1(1.0f, 0.95f, bl5Var.F));
                    bl5Var.f.a.a4.setScaleY(bm.U1(1.0f, 0.95f, bl5Var.F));
                }
                bl5Var.h.setAlpha(bl5Var.F);
                if (!z) {
                    bl5Var.h.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
