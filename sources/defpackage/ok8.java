package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;
public final class ok8 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final xl8 c;

    public ok8(xl8 xl8Var, boolean z, byte b) {
        this.a = b;
        this.c = xl8Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        float hideInterfaceAlpha;
        byte b = this.a;
        boolean z = this.b;
        xl8 xl8Var = this.c;
        switch (b) {
            case 0:
                if (!z) {
                    xl8Var.V2.setVisibility(8);
                    xl8Var.V2.k();
                    return;
                }
                return;
            default:
                vrb vrbVar = xl8Var.g0;
                b6 b6Var = xl8Var.c0;
                ImageView imageView = xl8Var.b0;
                ImageView imageView2 = xl8Var.a0;
                ul8 ul8Var = xl8Var.S0;
                float f2 = 0.0f;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                xl8Var.H3 = f;
                ul8Var.setTranslationY((-cm.M(8.0f)) * xl8Var.H3);
                ul8Var.setAlpha(1.0f - xl8Var.H3);
                imageView2.setTranslationY((-cm.M(8.0f)) * xl8Var.H3);
                imageView2.setAlpha(1.0f - xl8Var.H3);
                imageView.setTranslationY((-cm.M(8.0f)) * xl8Var.H3);
                imageView.setAlpha(1.0f - xl8Var.H3);
                b6Var.setTranslationY((-cm.M(8.0f)) * xl8Var.H3);
                b6Var.setAlpha((1.0f - xl8Var.H3) * xl8Var.I2);
                zk8 zk8Var = xl8Var.A1;
                if (zk8Var != null) {
                    zk8Var.setTranslationY(cm.M(8.0f) * xl8Var.H3);
                    xl8Var.A1.setAlpha(1.0f - xl8Var.H3);
                }
                if (vrbVar != null) {
                    vrbVar.setTranslationY((-cm.M(8.0f)) * xl8Var.H3);
                    vrbVar.setAlpha(1.0f - xl8Var.H3);
                }
                xl8Var.o0.setAlpha(1.0f - xl8Var.H3);
                tl8 tl8Var = xl8Var.u1;
                if (tl8Var != null) {
                    f2 = ((bub) tl8Var).d.Z;
                }
                hideInterfaceAlpha = xl8Var.getHideInterfaceAlpha();
                zk8 zk8Var2 = xl8Var.h0;
                if (zk8Var2 != null) {
                    zk8Var2.setAlpha((1.0f - xl8Var.H3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                ImageView imageView3 = xl8Var.r0;
                if (imageView3 != null) {
                    imageView3.setAlpha((1.0f - xl8Var.H3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                zk8 zk8Var3 = xl8Var.t0;
                if (zk8Var3 != null) {
                    zk8Var3.setAlpha((1.0f - xl8Var.H3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                rk8 rk8Var = xl8Var.F1;
                if (rk8Var != null) {
                    rk8Var.setAlpha(1.0f - xl8Var.H3);
                    xl8Var.invalidate();
                }
                xl8Var.G0.invalidate();
                return;
        }
    }
}
