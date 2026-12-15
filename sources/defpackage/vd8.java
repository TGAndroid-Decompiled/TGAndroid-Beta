package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;
public final class vd8 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final ff8 c;

    public vd8(ff8 ff8Var, boolean z, byte b) {
        this.a = b;
        this.c = ff8Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        float hideInterfaceAlpha;
        byte b = this.a;
        boolean z = this.b;
        ff8 ff8Var = this.c;
        switch (b) {
            case 0:
                if (!z) {
                    ff8Var.S2.setVisibility(8);
                    ff8Var.S2.k();
                    return;
                }
                return;
            default:
                ckb ckbVar = ff8Var.d0;
                b6 b6Var = ff8Var.W;
                ImageView imageView = ff8Var.V;
                ImageView imageView2 = ff8Var.U;
                cf8 cf8Var = ff8Var.P0;
                float f2 = 0.0f;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ff8Var.E3 = f;
                cf8Var.setTranslationY((-bm.M(8.0f)) * ff8Var.E3);
                cf8Var.setAlpha(1.0f - ff8Var.E3);
                imageView2.setTranslationY((-bm.M(8.0f)) * ff8Var.E3);
                imageView2.setAlpha(1.0f - ff8Var.E3);
                imageView.setTranslationY((-bm.M(8.0f)) * ff8Var.E3);
                imageView.setAlpha(1.0f - ff8Var.E3);
                b6Var.setTranslationY((-bm.M(8.0f)) * ff8Var.E3);
                b6Var.setAlpha((1.0f - ff8Var.E3) * ff8Var.F2);
                ge8 ge8Var = ff8Var.x1;
                if (ge8Var != null) {
                    ge8Var.setTranslationY(bm.M(8.0f) * ff8Var.E3);
                    ff8Var.x1.setAlpha(1.0f - ff8Var.E3);
                }
                if (ckbVar != null) {
                    ckbVar.setTranslationY((-bm.M(8.0f)) * ff8Var.E3);
                    ckbVar.setAlpha(1.0f - ff8Var.E3);
                }
                ff8Var.l0.setAlpha(1.0f - ff8Var.E3);
                bf8 bf8Var = ff8Var.r1;
                if (bf8Var != null) {
                    f2 = ((hmb) bf8Var).d.W;
                }
                hideInterfaceAlpha = ff8Var.getHideInterfaceAlpha();
                ge8 ge8Var2 = ff8Var.e0;
                if (ge8Var2 != null) {
                    ge8Var2.setAlpha((1.0f - ff8Var.E3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                ImageView imageView3 = ff8Var.o0;
                if (imageView3 != null) {
                    imageView3.setAlpha((1.0f - ff8Var.E3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                ge8 ge8Var3 = ff8Var.q0;
                if (ge8Var3 != null) {
                    ge8Var3.setAlpha((1.0f - ff8Var.E3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                yd8 yd8Var = ff8Var.C1;
                if (yd8Var != null) {
                    yd8Var.setAlpha(1.0f - ff8Var.E3);
                    ff8Var.invalidate();
                }
                ff8Var.D0.invalidate();
                return;
        }
    }
}
