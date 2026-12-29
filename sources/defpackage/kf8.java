package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;
public final class kf8 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final tg8 c;

    public kf8(tg8 tg8Var, boolean z, byte b) {
        this.a = b;
        this.c = tg8Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        float hideInterfaceAlpha;
        byte b = this.a;
        boolean z = this.b;
        tg8 tg8Var = this.c;
        switch (b) {
            case 0:
                if (!z) {
                    tg8Var.V2.setVisibility(8);
                    tg8Var.V2.k();
                    return;
                }
                return;
            default:
                yjb yjbVar = tg8Var.g0;
                a6 a6Var = tg8Var.c0;
                ImageView imageView = tg8Var.b0;
                ImageView imageView2 = tg8Var.a0;
                qg8 qg8Var = tg8Var.S0;
                float f2 = 0.0f;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                tg8Var.H3 = f;
                qg8Var.setTranslationY((-nm.M(8.0f)) * tg8Var.H3);
                qg8Var.setAlpha(1.0f - tg8Var.H3);
                imageView2.setTranslationY((-nm.M(8.0f)) * tg8Var.H3);
                imageView2.setAlpha(1.0f - tg8Var.H3);
                imageView.setTranslationY((-nm.M(8.0f)) * tg8Var.H3);
                imageView.setAlpha(1.0f - tg8Var.H3);
                a6Var.setTranslationY((-nm.M(8.0f)) * tg8Var.H3);
                a6Var.setAlpha((1.0f - tg8Var.H3) * tg8Var.I2);
                vf8 vf8Var = tg8Var.A1;
                if (vf8Var != null) {
                    vf8Var.setTranslationY(nm.M(8.0f) * tg8Var.H3);
                    tg8Var.A1.setAlpha(1.0f - tg8Var.H3);
                }
                if (yjbVar != null) {
                    yjbVar.setTranslationY((-nm.M(8.0f)) * tg8Var.H3);
                    yjbVar.setAlpha(1.0f - tg8Var.H3);
                }
                tg8Var.o0.setAlpha(1.0f - tg8Var.H3);
                pg8 pg8Var = tg8Var.u1;
                if (pg8Var != null) {
                    f2 = ((cmb) pg8Var).d.Z;
                }
                hideInterfaceAlpha = tg8Var.getHideInterfaceAlpha();
                vf8 vf8Var2 = tg8Var.h0;
                if (vf8Var2 != null) {
                    vf8Var2.setAlpha((1.0f - tg8Var.H3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                ImageView imageView3 = tg8Var.r0;
                if (imageView3 != null) {
                    imageView3.setAlpha((1.0f - tg8Var.H3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                vf8 vf8Var3 = tg8Var.t0;
                if (vf8Var3 != null) {
                    vf8Var3.setAlpha((1.0f - tg8Var.H3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                nf8 nf8Var = tg8Var.F1;
                if (nf8Var != null) {
                    nf8Var.setAlpha(1.0f - tg8Var.H3);
                    tg8Var.invalidate();
                }
                tg8Var.G0.invalidate();
                return;
        }
    }
}
