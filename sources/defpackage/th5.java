package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class th5 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final uh5 c;

    public th5(uh5 uh5Var, boolean z, byte b) {
        this.a = b;
        this.c = uh5Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        vv1 vv1Var;
        eu euVar;
        byte b = this.a;
        float f = 0.0f;
        boolean z = this.b;
        uh5 uh5Var = this.c;
        switch (b) {
            case 0:
                if (z) {
                    f = 1.0f;
                }
                uh5Var.x = f;
                uh5Var.e.setTranslationY(f * gl.M(48.0f));
                uh5Var.e.setPadding(0, 0, 0, (int) (uh5Var.x * gl.M(48.0f)));
                return;
            default:
                if (z) {
                    f = 1.0f;
                }
                uh5Var.F = f;
                uh5Var.n.setScaleX(gl.S1(0.95f, 1.0f, f));
                uh5Var.n.setScaleY(gl.S1(0.95f, 1.0f, uh5Var.F));
                wr1 wr1Var = uh5Var.f;
                if (wr1Var != null && (vv1Var = wr1Var.a) != null && (euVar = vv1Var.a4) != null) {
                    euVar.setScaleX(gl.S1(1.0f, 0.95f, uh5Var.F));
                    uh5Var.f.a.a4.setScaleY(gl.S1(1.0f, 0.95f, uh5Var.F));
                }
                uh5Var.h.setAlpha(uh5Var.F);
                if (!z) {
                    uh5Var.h.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
