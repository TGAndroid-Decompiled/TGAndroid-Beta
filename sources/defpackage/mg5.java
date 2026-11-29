package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class mg5 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final ng5 c;

    public mg5(ng5 ng5Var, boolean z, byte b) {
        this.a = b;
        this.c = ng5Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        gw1 gw1Var;
        fv fvVar;
        byte b = this.a;
        float f = 0.0f;
        boolean z = this.b;
        ng5 ng5Var = this.c;
        switch (b) {
            case 0:
                if (z) {
                    f = 1.0f;
                }
                ng5Var.x = f;
                ng5Var.e.setTranslationY(f * hm.L(48.0f));
                ng5Var.e.setPadding(0, 0, 0, (int) (ng5Var.x * hm.L(48.0f)));
                return;
            default:
                if (z) {
                    f = 1.0f;
                }
                ng5Var.F = f;
                ng5Var.n.setScaleX(hm.R1(0.95f, 1.0f, f));
                ng5Var.n.setScaleY(hm.R1(0.95f, 1.0f, ng5Var.F));
                js1 js1Var = ng5Var.f;
                if (js1Var != null && (gw1Var = js1Var.a) != null && (fvVar = gw1Var.a4) != null) {
                    fvVar.setScaleX(hm.R1(1.0f, 0.95f, ng5Var.F));
                    ng5Var.f.a.a4.setScaleY(hm.R1(1.0f, 0.95f, ng5Var.F));
                }
                ng5Var.h.setAlpha(ng5Var.F);
                if (!z) {
                    ng5Var.h.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
