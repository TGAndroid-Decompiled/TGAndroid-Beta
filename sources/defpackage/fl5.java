package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fl5 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final gl5 c;

    public fl5(gl5 gl5Var, boolean z, byte b) {
        this.a = b;
        this.c = gl5Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ow1 ow1Var;
        cv cvVar;
        byte b = this.a;
        float f = 0.0f;
        boolean z = this.b;
        gl5 gl5Var = this.c;
        switch (b) {
            case 0:
                if (z) {
                    f = 1.0f;
                }
                gl5Var.x = f;
                gl5Var.e.setTranslationY(f * bm.M(48.0f));
                gl5Var.e.setPadding(0, 0, 0, (int) (gl5Var.x * bm.M(48.0f)));
                return;
            default:
                if (z) {
                    f = 1.0f;
                }
                gl5Var.F = f;
                gl5Var.n.setScaleX(bm.U1(0.95f, 1.0f, f));
                gl5Var.n.setScaleY(bm.U1(0.95f, 1.0f, gl5Var.F));
                ss1 ss1Var = gl5Var.f;
                if (ss1Var != null && (ow1Var = ss1Var.a) != null && (cvVar = ow1Var.a4) != null) {
                    cvVar.setScaleX(bm.U1(1.0f, 0.95f, gl5Var.F));
                    gl5Var.f.a.a4.setScaleY(bm.U1(1.0f, 0.95f, gl5Var.F));
                }
                gl5Var.h.setAlpha(gl5Var.F);
                if (!z) {
                    gl5Var.h.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
