package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vq5 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final wq5 c;

    public vq5(wq5 wq5Var, boolean z, byte b) {
        this.a = b;
        this.c = wq5Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        zx1 zx1Var;
        cw cwVar;
        byte b = this.a;
        float f = 0.0f;
        boolean z = this.b;
        wq5 wq5Var = this.c;
        switch (b) {
            case 0:
                if (z) {
                    f = 1.0f;
                }
                wq5Var.x = f;
                wq5Var.e.setTranslationY(f * an.M(48.0f));
                wq5Var.e.setPadding(0, 0, 0, (int) (wq5Var.x * an.M(48.0f)));
                return;
            default:
                if (z) {
                    f = 1.0f;
                }
                wq5Var.I = f;
                wq5Var.n.setScaleX(an.V1(0.95f, 1.0f, f));
                wq5Var.n.setScaleY(an.V1(0.95f, 1.0f, wq5Var.I));
                au1 au1Var = wq5Var.f;
                if (au1Var != null && (zx1Var = au1Var.a) != null && (cwVar = zx1Var.e4) != null) {
                    cwVar.setScaleX(an.V1(1.0f, 0.95f, wq5Var.I));
                    wq5Var.f.a.e4.setScaleY(an.V1(1.0f, 0.95f, wq5Var.I));
                }
                wq5Var.h.setAlpha(wq5Var.I);
                if (!z) {
                    wq5Var.h.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
