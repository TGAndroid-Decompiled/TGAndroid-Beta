package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class mi5 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final ni5 c;

    public mi5(ni5 ni5Var, boolean z, byte b) {
        this.a = b;
        this.c = ni5Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        iw1 iw1Var;
        ru ruVar;
        byte b = this.a;
        float f = 0.0f;
        boolean z = this.b;
        ni5 ni5Var = this.c;
        switch (b) {
            case 0:
                if (z) {
                    f = 1.0f;
                }
                ni5Var.x = f;
                ni5Var.e.setTranslationY(f * ol.M(48.0f));
                ni5Var.e.setPadding(0, 0, 0, (int) (ni5Var.x * ol.M(48.0f)));
                return;
            default:
                if (z) {
                    f = 1.0f;
                }
                ni5Var.F = f;
                ni5Var.n.setScaleX(ol.S1(0.95f, 1.0f, f));
                ni5Var.n.setScaleY(ol.S1(0.95f, 1.0f, ni5Var.F));
                js1 js1Var = ni5Var.f;
                if (js1Var != null && (iw1Var = js1Var.a) != null && (ruVar = iw1Var.a4) != null) {
                    ruVar.setScaleX(ol.S1(1.0f, 0.95f, ni5Var.F));
                    ni5Var.f.a.a4.setScaleY(ol.S1(1.0f, 0.95f, ni5Var.F));
                }
                ni5Var.h.setAlpha(ni5Var.F);
                if (!z) {
                    ni5Var.h.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
