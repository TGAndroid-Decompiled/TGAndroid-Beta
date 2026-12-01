package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class sh5 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final th5 c;

    public sh5(th5 th5Var, boolean z, byte b) {
        this.a = b;
        this.c = th5Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        vv1 vv1Var;
        eu euVar;
        byte b = this.a;
        float f = 0.0f;
        boolean z = this.b;
        th5 th5Var = this.c;
        switch (b) {
            case 0:
                if (z) {
                    f = 1.0f;
                }
                th5Var.x = f;
                th5Var.e.setTranslationY(f * gl.M(48.0f));
                th5Var.e.setPadding(0, 0, 0, (int) (th5Var.x * gl.M(48.0f)));
                return;
            default:
                if (z) {
                    f = 1.0f;
                }
                th5Var.F = f;
                th5Var.n.setScaleX(gl.S1(0.95f, 1.0f, f));
                th5Var.n.setScaleY(gl.S1(0.95f, 1.0f, th5Var.F));
                wr1 wr1Var = th5Var.f;
                if (wr1Var != null && (vv1Var = wr1Var.a) != null && (euVar = vv1Var.a4) != null) {
                    euVar.setScaleX(gl.S1(1.0f, 0.95f, th5Var.F));
                    th5Var.f.a.a4.setScaleY(gl.S1(1.0f, 0.95f, th5Var.F));
                }
                th5Var.h.setAlpha(th5Var.F);
                if (!z) {
                    th5Var.h.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
