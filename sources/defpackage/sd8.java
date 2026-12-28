package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;
public final class sd8 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final bf8 c;

    public sd8(bf8 bf8Var, boolean z, byte b) {
        this.a = b;
        this.c = bf8Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        float hideInterfaceAlpha;
        byte b = this.a;
        boolean z = this.b;
        bf8 bf8Var = this.c;
        switch (b) {
            case 0:
                if (!z) {
                    bf8Var.V2.setVisibility(8);
                    bf8Var.V2.k();
                    return;
                }
                return;
            default:
                dib dibVar = bf8Var.g0;
                a6 a6Var = bf8Var.c0;
                ImageView imageView = bf8Var.b0;
                ImageView imageView2 = bf8Var.a0;
                ye8 ye8Var = bf8Var.S0;
                float f2 = 0.0f;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                bf8Var.H3 = f;
                ye8Var.setTranslationY((-nm.M(8.0f)) * bf8Var.H3);
                ye8Var.setAlpha(1.0f - bf8Var.H3);
                imageView2.setTranslationY((-nm.M(8.0f)) * bf8Var.H3);
                imageView2.setAlpha(1.0f - bf8Var.H3);
                imageView.setTranslationY((-nm.M(8.0f)) * bf8Var.H3);
                imageView.setAlpha(1.0f - bf8Var.H3);
                a6Var.setTranslationY((-nm.M(8.0f)) * bf8Var.H3);
                a6Var.setAlpha((1.0f - bf8Var.H3) * bf8Var.I2);
                de8 de8Var = bf8Var.A1;
                if (de8Var != null) {
                    de8Var.setTranslationY(nm.M(8.0f) * bf8Var.H3);
                    bf8Var.A1.setAlpha(1.0f - bf8Var.H3);
                }
                if (dibVar != null) {
                    dibVar.setTranslationY((-nm.M(8.0f)) * bf8Var.H3);
                    dibVar.setAlpha(1.0f - bf8Var.H3);
                }
                bf8Var.o0.setAlpha(1.0f - bf8Var.H3);
                xe8 xe8Var = bf8Var.u1;
                if (xe8Var != null) {
                    f2 = ((hkb) xe8Var).d.Z;
                }
                hideInterfaceAlpha = bf8Var.getHideInterfaceAlpha();
                de8 de8Var2 = bf8Var.h0;
                if (de8Var2 != null) {
                    de8Var2.setAlpha((1.0f - bf8Var.H3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                ImageView imageView3 = bf8Var.r0;
                if (imageView3 != null) {
                    imageView3.setAlpha((1.0f - bf8Var.H3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                de8 de8Var3 = bf8Var.t0;
                if (de8Var3 != null) {
                    de8Var3.setAlpha((1.0f - bf8Var.H3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                vd8 vd8Var = bf8Var.F1;
                if (vd8Var != null) {
                    vd8Var.setAlpha(1.0f - bf8Var.H3);
                    bf8Var.invalidate();
                }
                bf8Var.G0.invalidate();
                return;
        }
    }
}
