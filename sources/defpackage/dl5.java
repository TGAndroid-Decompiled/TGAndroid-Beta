package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class dl5 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final el5 c;

    public dl5(el5 el5Var, boolean z, byte b) {
        this.a = b;
        this.c = el5Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ow1 ow1Var;
        cv cvVar;
        byte b = this.a;
        float f = 0.0f;
        boolean z = this.b;
        el5 el5Var = this.c;
        switch (b) {
            case 0:
                if (z) {
                    f = 1.0f;
                }
                el5Var.x = f;
                el5Var.e.setTranslationY(f * bm.M(48.0f));
                el5Var.e.setPadding(0, 0, 0, (int) (el5Var.x * bm.M(48.0f)));
                return;
            default:
                if (z) {
                    f = 1.0f;
                }
                el5Var.F = f;
                el5Var.n.setScaleX(bm.U1(0.95f, 1.0f, f));
                el5Var.n.setScaleY(bm.U1(0.95f, 1.0f, el5Var.F));
                ss1 ss1Var = el5Var.f;
                if (ss1Var != null && (ow1Var = ss1Var.a) != null && (cvVar = ow1Var.a4) != null) {
                    cvVar.setScaleX(bm.U1(1.0f, 0.95f, el5Var.F));
                    el5Var.f.a.a4.setScaleY(bm.U1(1.0f, 0.95f, el5Var.F));
                }
                el5Var.h.setAlpha(el5Var.F);
                if (!z) {
                    el5Var.h.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
