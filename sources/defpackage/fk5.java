package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fk5 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final gk5 c;

    public fk5(gk5 gk5Var, boolean z, byte b) {
        this.a = b;
        this.c = gk5Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ow1 ow1Var;
        bv bvVar;
        byte b = this.a;
        float f = 0.0f;
        boolean z = this.b;
        gk5 gk5Var = this.c;
        switch (b) {
            case 0:
                if (z) {
                    f = 1.0f;
                }
                gk5Var.x = f;
                gk5Var.e.setTranslationY(f * am.M(48.0f));
                gk5Var.e.setPadding(0, 0, 0, (int) (gk5Var.x * am.M(48.0f)));
                return;
            default:
                if (z) {
                    f = 1.0f;
                }
                gk5Var.F = f;
                gk5Var.n.setScaleX(am.U1(0.95f, 1.0f, f));
                gk5Var.n.setScaleY(am.U1(0.95f, 1.0f, gk5Var.F));
                ss1 ss1Var = gk5Var.f;
                if (ss1Var != null && (ow1Var = ss1Var.a) != null && (bvVar = ow1Var.a4) != null) {
                    bvVar.setScaleX(am.U1(1.0f, 0.95f, gk5Var.F));
                    gk5Var.f.a.a4.setScaleY(am.U1(1.0f, 0.95f, gk5Var.F));
                }
                gk5Var.h.setAlpha(gk5Var.F);
                if (!z) {
                    gk5Var.h.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
