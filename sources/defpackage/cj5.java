package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class cj5 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final dj5 c;

    public cj5(dj5 dj5Var, boolean z, byte b) {
        this.a = b;
        this.c = dj5Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        nw1 nw1Var;
        xu xuVar;
        byte b = this.a;
        float f = 0.0f;
        boolean z = this.b;
        dj5 dj5Var = this.c;
        switch (b) {
            case 0:
                if (z) {
                    f = 1.0f;
                }
                dj5Var.x = f;
                dj5Var.e.setTranslationY(f * ul.M(48.0f));
                dj5Var.e.setPadding(0, 0, 0, (int) (dj5Var.x * ul.M(48.0f)));
                return;
            default:
                if (z) {
                    f = 1.0f;
                }
                dj5Var.F = f;
                dj5Var.n.setScaleX(ul.T1(0.95f, 1.0f, f));
                dj5Var.n.setScaleY(ul.T1(0.95f, 1.0f, dj5Var.F));
                ps1 ps1Var = dj5Var.f;
                if (ps1Var != null && (nw1Var = ps1Var.a) != null && (xuVar = nw1Var.a4) != null) {
                    xuVar.setScaleX(ul.T1(1.0f, 0.95f, dj5Var.F));
                    dj5Var.f.a.a4.setScaleY(ul.T1(1.0f, 0.95f, dj5Var.F));
                }
                dj5Var.h.setAlpha(dj5Var.F);
                if (!z) {
                    dj5Var.h.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
