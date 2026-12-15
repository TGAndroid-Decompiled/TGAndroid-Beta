package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class cl5 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final dl5 c;

    public cl5(dl5 dl5Var, boolean z, byte b) {
        this.a = b;
        this.c = dl5Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ow1 ow1Var;
        cv cvVar;
        byte b = this.a;
        float f = 0.0f;
        boolean z = this.b;
        dl5 dl5Var = this.c;
        switch (b) {
            case 0:
                if (z) {
                    f = 1.0f;
                }
                dl5Var.x = f;
                dl5Var.e.setTranslationY(f * bm.M(48.0f));
                dl5Var.e.setPadding(0, 0, 0, (int) (dl5Var.x * bm.M(48.0f)));
                return;
            default:
                if (z) {
                    f = 1.0f;
                }
                dl5Var.F = f;
                dl5Var.n.setScaleX(bm.U1(0.95f, 1.0f, f));
                dl5Var.n.setScaleY(bm.U1(0.95f, 1.0f, dl5Var.F));
                ss1 ss1Var = dl5Var.f;
                if (ss1Var != null && (ow1Var = ss1Var.a) != null && (cvVar = ow1Var.a4) != null) {
                    cvVar.setScaleX(bm.U1(1.0f, 0.95f, dl5Var.F));
                    dl5Var.f.a.a4.setScaleY(bm.U1(1.0f, 0.95f, dl5Var.F));
                }
                dl5Var.h.setAlpha(dl5Var.F);
                if (!z) {
                    dl5Var.h.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
