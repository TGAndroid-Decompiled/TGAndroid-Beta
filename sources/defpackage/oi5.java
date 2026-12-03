package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class oi5 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final pi5 c;

    public oi5(pi5 pi5Var, boolean z, byte b) {
        this.a = b;
        this.c = pi5Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        jw1 jw1Var;
        su suVar;
        byte b = this.a;
        float f = 0.0f;
        boolean z = this.b;
        pi5 pi5Var = this.c;
        switch (b) {
            case 0:
                if (z) {
                    f = 1.0f;
                }
                pi5Var.x = f;
                pi5Var.e.setTranslationY(f * pl.M(48.0f));
                pi5Var.e.setPadding(0, 0, 0, (int) (pi5Var.x * pl.M(48.0f)));
                return;
            default:
                if (z) {
                    f = 1.0f;
                }
                pi5Var.F = f;
                pi5Var.n.setScaleX(pl.T1(0.95f, 1.0f, f));
                pi5Var.n.setScaleY(pl.T1(0.95f, 1.0f, pi5Var.F));
                ks1 ks1Var = pi5Var.f;
                if (ks1Var != null && (jw1Var = ks1Var.a) != null && (suVar = jw1Var.a4) != null) {
                    suVar.setScaleX(pl.T1(1.0f, 0.95f, pi5Var.F));
                    pi5Var.f.a.a4.setScaleY(pl.T1(1.0f, 0.95f, pi5Var.F));
                }
                pi5Var.h.setAlpha(pi5Var.F);
                if (!z) {
                    pi5Var.h.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
