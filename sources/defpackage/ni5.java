package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ni5 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final oi5 c;

    public ni5(oi5 oi5Var, boolean z, byte b) {
        this.a = b;
        this.c = oi5Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        iw1 iw1Var;
        ru ruVar;
        byte b = this.a;
        float f = 0.0f;
        boolean z = this.b;
        oi5 oi5Var = this.c;
        switch (b) {
            case 0:
                if (z) {
                    f = 1.0f;
                }
                oi5Var.x = f;
                oi5Var.e.setTranslationY(f * ol.M(48.0f));
                oi5Var.e.setPadding(0, 0, 0, (int) (oi5Var.x * ol.M(48.0f)));
                return;
            default:
                if (z) {
                    f = 1.0f;
                }
                oi5Var.F = f;
                oi5Var.n.setScaleX(ol.S1(0.95f, 1.0f, f));
                oi5Var.n.setScaleY(ol.S1(0.95f, 1.0f, oi5Var.F));
                js1 js1Var = oi5Var.f;
                if (js1Var != null && (iw1Var = js1Var.a) != null && (ruVar = iw1Var.a4) != null) {
                    ruVar.setScaleX(ol.S1(1.0f, 0.95f, oi5Var.F));
                    oi5Var.f.a.a4.setScaleY(ol.S1(1.0f, 0.95f, oi5Var.F));
                }
                oi5Var.h.setAlpha(oi5Var.F);
                if (!z) {
                    oi5Var.h.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
