package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;
public final class pc8 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final zd8 c;

    public pc8(zd8 zd8Var, boolean z, byte b) {
        this.a = b;
        this.c = zd8Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        float hideInterfaceAlpha;
        byte b = this.a;
        boolean z = this.b;
        zd8 zd8Var = this.c;
        switch (b) {
            case 0:
                if (!z) {
                    zd8Var.R2.setVisibility(8);
                    zd8Var.R2.k();
                    return;
                }
                return;
            default:
                fib fibVar = zd8Var.c0;
                b6 b6Var = zd8Var.V;
                ImageView imageView = zd8Var.U;
                ImageView imageView2 = zd8Var.T;
                wd8 wd8Var = zd8Var.O0;
                float f2 = 0.0f;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                zd8Var.D3 = f;
                wd8Var.setTranslationY((-am.M(8.0f)) * zd8Var.D3);
                wd8Var.setAlpha(1.0f - zd8Var.D3);
                imageView2.setTranslationY((-am.M(8.0f)) * zd8Var.D3);
                imageView2.setAlpha(1.0f - zd8Var.D3);
                imageView.setTranslationY((-am.M(8.0f)) * zd8Var.D3);
                imageView.setAlpha(1.0f - zd8Var.D3);
                b6Var.setTranslationY((-am.M(8.0f)) * zd8Var.D3);
                b6Var.setAlpha((1.0f - zd8Var.D3) * zd8Var.E2);
                ad8 ad8Var = zd8Var.w1;
                if (ad8Var != null) {
                    ad8Var.setTranslationY(am.M(8.0f) * zd8Var.D3);
                    zd8Var.w1.setAlpha(1.0f - zd8Var.D3);
                }
                if (fibVar != null) {
                    fibVar.setTranslationY((-am.M(8.0f)) * zd8Var.D3);
                    fibVar.setAlpha(1.0f - zd8Var.D3);
                }
                zd8Var.k0.setAlpha(1.0f - zd8Var.D3);
                vd8 vd8Var = zd8Var.q1;
                if (vd8Var != null) {
                    f2 = ((lkb) vd8Var).d.W;
                }
                hideInterfaceAlpha = zd8Var.getHideInterfaceAlpha();
                ad8 ad8Var2 = zd8Var.d0;
                if (ad8Var2 != null) {
                    ad8Var2.setAlpha((1.0f - zd8Var.D3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                ImageView imageView3 = zd8Var.n0;
                if (imageView3 != null) {
                    imageView3.setAlpha((1.0f - zd8Var.D3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                ad8 ad8Var3 = zd8Var.p0;
                if (ad8Var3 != null) {
                    ad8Var3.setAlpha((1.0f - zd8Var.D3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                sc8 sc8Var = zd8Var.B1;
                if (sc8Var != null) {
                    sc8Var.setAlpha(1.0f - zd8Var.D3);
                    zd8Var.invalidate();
                }
                zd8Var.C0.invalidate();
                return;
        }
    }
}
