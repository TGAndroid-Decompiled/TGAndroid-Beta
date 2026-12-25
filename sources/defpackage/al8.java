package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;
public final class al8 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final jm8 c;

    public al8(jm8 jm8Var, boolean z, byte b) {
        this.a = b;
        this.c = jm8Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        float hideInterfaceAlpha;
        byte b = this.a;
        boolean z = this.b;
        jm8 jm8Var = this.c;
        switch (b) {
            case 0:
                if (!z) {
                    jm8Var.V2.setVisibility(8);
                    jm8Var.V2.k();
                    return;
                }
                return;
            default:
                zsb zsbVar = jm8Var.g0;
                b6 b6Var = jm8Var.c0;
                ImageView imageView = jm8Var.b0;
                ImageView imageView2 = jm8Var.a0;
                gm8 gm8Var = jm8Var.S0;
                float f2 = 0.0f;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                jm8Var.H3 = f;
                gm8Var.setTranslationY((-cn.M(8.0f)) * jm8Var.H3);
                gm8Var.setAlpha(1.0f - jm8Var.H3);
                imageView2.setTranslationY((-cn.M(8.0f)) * jm8Var.H3);
                imageView2.setAlpha(1.0f - jm8Var.H3);
                imageView.setTranslationY((-cn.M(8.0f)) * jm8Var.H3);
                imageView.setAlpha(1.0f - jm8Var.H3);
                b6Var.setTranslationY((-cn.M(8.0f)) * jm8Var.H3);
                b6Var.setAlpha((1.0f - jm8Var.H3) * jm8Var.I2);
                ll8 ll8Var = jm8Var.A1;
                if (ll8Var != null) {
                    ll8Var.setTranslationY(cn.M(8.0f) * jm8Var.H3);
                    jm8Var.A1.setAlpha(1.0f - jm8Var.H3);
                }
                if (zsbVar != null) {
                    zsbVar.setTranslationY((-cn.M(8.0f)) * jm8Var.H3);
                    zsbVar.setAlpha(1.0f - jm8Var.H3);
                }
                jm8Var.o0.setAlpha(1.0f - jm8Var.H3);
                fm8 fm8Var = jm8Var.u1;
                if (fm8Var != null) {
                    f2 = ((evb) fm8Var).d.Z;
                }
                hideInterfaceAlpha = jm8Var.getHideInterfaceAlpha();
                ll8 ll8Var2 = jm8Var.h0;
                if (ll8Var2 != null) {
                    ll8Var2.setAlpha((1.0f - jm8Var.H3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                ImageView imageView3 = jm8Var.r0;
                if (imageView3 != null) {
                    imageView3.setAlpha((1.0f - jm8Var.H3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                ll8 ll8Var3 = jm8Var.t0;
                if (ll8Var3 != null) {
                    ll8Var3.setAlpha((1.0f - jm8Var.H3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                dl8 dl8Var = jm8Var.F1;
                if (dl8Var != null) {
                    dl8Var.setAlpha(1.0f - jm8Var.H3);
                    jm8Var.invalidate();
                }
                jm8Var.G0.invalidate();
                return;
        }
    }
}
