package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vg5 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final wg5 c;

    public vg5(wg5 wg5Var, boolean z, byte b) {
        this.a = b;
        this.c = wg5Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        jv1 jv1Var;
        fu fuVar;
        byte b = this.a;
        float f = 0.0f;
        boolean z = this.b;
        wg5 wg5Var = this.c;
        switch (b) {
            case 0:
                if (z) {
                    f = 1.0f;
                }
                wg5Var.x = f;
                wg5Var.e.setTranslationY(f * hl.M(48.0f));
                wg5Var.e.setPadding(0, 0, 0, (int) (wg5Var.x * hl.M(48.0f)));
                return;
            default:
                if (z) {
                    f = 1.0f;
                }
                wg5Var.F = f;
                wg5Var.n.setScaleX(hl.S1(0.95f, 1.0f, f));
                wg5Var.n.setScaleY(hl.S1(0.95f, 1.0f, wg5Var.F));
                lr1 lr1Var = wg5Var.f;
                if (lr1Var != null && (jv1Var = lr1Var.a) != null && (fuVar = jv1Var.a4) != null) {
                    fuVar.setScaleX(hl.S1(1.0f, 0.95f, wg5Var.F));
                    wg5Var.f.a.a4.setScaleY(hl.S1(1.0f, 0.95f, wg5Var.F));
                }
                wg5Var.h.setAlpha(wg5Var.F);
                if (!z) {
                    wg5Var.h.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
