package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class gk5 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final hk5 c;

    public gk5(hk5 hk5Var, boolean z, byte b) {
        this.a = b;
        this.c = hk5Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        rw1 rw1Var;
        cv cvVar;
        byte b = this.a;
        float f = 0.0f;
        boolean z = this.b;
        hk5 hk5Var = this.c;
        switch (b) {
            case 0:
                if (z) {
                    f = 1.0f;
                }
                hk5Var.x = f;
                hk5Var.e.setTranslationY(f * bm.M(48.0f));
                hk5Var.e.setPadding(0, 0, 0, (int) (hk5Var.x * bm.M(48.0f)));
                return;
            default:
                if (z) {
                    f = 1.0f;
                }
                hk5Var.F = f;
                hk5Var.n.setScaleX(bm.U1(0.95f, 1.0f, f));
                hk5Var.n.setScaleY(bm.U1(0.95f, 1.0f, hk5Var.F));
                us1 us1Var = hk5Var.f;
                if (us1Var != null && (rw1Var = us1Var.a) != null && (cvVar = rw1Var.a4) != null) {
                    cvVar.setScaleX(bm.U1(1.0f, 0.95f, hk5Var.F));
                    hk5Var.f.a.a4.setScaleY(bm.U1(1.0f, 0.95f, hk5Var.F));
                }
                hk5Var.h.setAlpha(hk5Var.F);
                if (!z) {
                    hk5Var.h.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
