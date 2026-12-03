package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;
public final class ca8 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final nb8 c;

    public ca8(nb8 nb8Var, boolean z, byte b) {
        this.a = b;
        this.c = nb8Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        float hideInterfaceAlpha;
        byte b = this.a;
        boolean z = this.b;
        nb8 nb8Var = this.c;
        switch (b) {
            case 0:
                if (!z) {
                    nb8Var.l3.setVisibility(8);
                    nb8Var.l3.k();
                    return;
                }
                return;
            default:
                sfb sfbVar = nb8Var.w0;
                b6 b6Var = nb8Var.s0;
                ImageView imageView = nb8Var.r0;
                ImageView imageView2 = nb8Var.q0;
                kb8 kb8Var = nb8Var.i1;
                float f2 = 0.0f;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                nb8Var.X3 = f;
                kb8Var.setTranslationY((-ol.M(8.0f)) * nb8Var.X3);
                kb8Var.setAlpha(1.0f - nb8Var.X3);
                imageView2.setTranslationY((-ol.M(8.0f)) * nb8Var.X3);
                imageView2.setAlpha(1.0f - nb8Var.X3);
                imageView.setTranslationY((-ol.M(8.0f)) * nb8Var.X3);
                imageView.setAlpha(1.0f - nb8Var.X3);
                b6Var.setTranslationY((-ol.M(8.0f)) * nb8Var.X3);
                b6Var.setAlpha((1.0f - nb8Var.X3) * nb8Var.Y2);
                na8 na8Var = nb8Var.Q1;
                if (na8Var != null) {
                    na8Var.setTranslationY(ol.M(8.0f) * nb8Var.X3);
                    nb8Var.Q1.setAlpha(1.0f - nb8Var.X3);
                }
                if (sfbVar != null) {
                    sfbVar.setTranslationY((-ol.M(8.0f)) * nb8Var.X3);
                    sfbVar.setAlpha(1.0f - nb8Var.X3);
                }
                nb8Var.E0.setAlpha(1.0f - nb8Var.X3);
                ib8 ib8Var = nb8Var.K1;
                if (ib8Var != null) {
                    f2 = ((xhb) ib8Var).d.W;
                }
                hideInterfaceAlpha = nb8Var.getHideInterfaceAlpha();
                na8 na8Var2 = nb8Var.x0;
                if (na8Var2 != null) {
                    na8Var2.setAlpha((1.0f - nb8Var.X3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                ImageView imageView3 = nb8Var.H0;
                if (imageView3 != null) {
                    imageView3.setAlpha((1.0f - nb8Var.X3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                na8 na8Var3 = nb8Var.J0;
                if (na8Var3 != null) {
                    na8Var3.setAlpha((1.0f - nb8Var.X3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                fa8 fa8Var = nb8Var.V1;
                if (fa8Var != null) {
                    fa8Var.setAlpha(1.0f - nb8Var.X3);
                    nb8Var.invalidate();
                }
                nb8Var.W0.invalidate();
                return;
        }
    }
}
