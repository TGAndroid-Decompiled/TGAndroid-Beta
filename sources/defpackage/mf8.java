package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;
public final class mf8 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final vg8 c;

    public mf8(vg8 vg8Var, boolean z, byte b) {
        this.a = b;
        this.c = vg8Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        float hideInterfaceAlpha;
        byte b = this.a;
        boolean z = this.b;
        vg8 vg8Var = this.c;
        switch (b) {
            case 0:
                if (!z) {
                    vg8Var.S2.setVisibility(8);
                    vg8Var.S2.k();
                    return;
                }
                return;
            default:
                cmb cmbVar = vg8Var.d0;
                b6 b6Var = vg8Var.W;
                ImageView imageView = vg8Var.V;
                ImageView imageView2 = vg8Var.U;
                sg8 sg8Var = vg8Var.P0;
                float f2 = 0.0f;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                vg8Var.E3 = f;
                sg8Var.setTranslationY((-bm.M(8.0f)) * vg8Var.E3);
                sg8Var.setAlpha(1.0f - vg8Var.E3);
                imageView2.setTranslationY((-bm.M(8.0f)) * vg8Var.E3);
                imageView2.setAlpha(1.0f - vg8Var.E3);
                imageView.setTranslationY((-bm.M(8.0f)) * vg8Var.E3);
                imageView.setAlpha(1.0f - vg8Var.E3);
                b6Var.setTranslationY((-bm.M(8.0f)) * vg8Var.E3);
                b6Var.setAlpha((1.0f - vg8Var.E3) * vg8Var.F2);
                xf8 xf8Var = vg8Var.x1;
                if (xf8Var != null) {
                    xf8Var.setTranslationY(bm.M(8.0f) * vg8Var.E3);
                    vg8Var.x1.setAlpha(1.0f - vg8Var.E3);
                }
                if (cmbVar != null) {
                    cmbVar.setTranslationY((-bm.M(8.0f)) * vg8Var.E3);
                    cmbVar.setAlpha(1.0f - vg8Var.E3);
                }
                vg8Var.l0.setAlpha(1.0f - vg8Var.E3);
                rg8 rg8Var = vg8Var.r1;
                if (rg8Var != null) {
                    f2 = ((hob) rg8Var).d.W;
                }
                hideInterfaceAlpha = vg8Var.getHideInterfaceAlpha();
                xf8 xf8Var2 = vg8Var.e0;
                if (xf8Var2 != null) {
                    xf8Var2.setAlpha((1.0f - vg8Var.E3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                ImageView imageView3 = vg8Var.o0;
                if (imageView3 != null) {
                    imageView3.setAlpha((1.0f - vg8Var.E3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                xf8 xf8Var3 = vg8Var.q0;
                if (xf8Var3 != null) {
                    xf8Var3.setAlpha((1.0f - vg8Var.E3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                pf8 pf8Var = vg8Var.C1;
                if (pf8Var != null) {
                    pf8Var.setAlpha(1.0f - vg8Var.E3);
                    vg8Var.invalidate();
                }
                vg8Var.D0.invalidate();
                return;
        }
    }
}
