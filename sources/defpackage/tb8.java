package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;
public final class tb8 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final dd8 c;

    public tb8(dd8 dd8Var, boolean z, byte b) {
        this.a = b;
        this.c = dd8Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        float hideInterfaceAlpha;
        byte b = this.a;
        boolean z = this.b;
        dd8 dd8Var = this.c;
        switch (b) {
            case 0:
                if (!z) {
                    dd8Var.R2.setVisibility(8);
                    dd8Var.R2.k();
                    return;
                }
                return;
            default:
                phb phbVar = dd8Var.c0;
                b6 b6Var = dd8Var.V;
                ImageView imageView = dd8Var.U;
                ImageView imageView2 = dd8Var.T;
                ad8 ad8Var = dd8Var.O0;
                float f2 = 0.0f;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                dd8Var.D3 = f;
                ad8Var.setTranslationY((-ul.M(8.0f)) * dd8Var.D3);
                ad8Var.setAlpha(1.0f - dd8Var.D3);
                imageView2.setTranslationY((-ul.M(8.0f)) * dd8Var.D3);
                imageView2.setAlpha(1.0f - dd8Var.D3);
                imageView.setTranslationY((-ul.M(8.0f)) * dd8Var.D3);
                imageView.setAlpha(1.0f - dd8Var.D3);
                b6Var.setTranslationY((-ul.M(8.0f)) * dd8Var.D3);
                b6Var.setAlpha((1.0f - dd8Var.D3) * dd8Var.E2);
                ec8 ec8Var = dd8Var.w1;
                if (ec8Var != null) {
                    ec8Var.setTranslationY(ul.M(8.0f) * dd8Var.D3);
                    dd8Var.w1.setAlpha(1.0f - dd8Var.D3);
                }
                if (phbVar != null) {
                    phbVar.setTranslationY((-ul.M(8.0f)) * dd8Var.D3);
                    phbVar.setAlpha(1.0f - dd8Var.D3);
                }
                dd8Var.k0.setAlpha(1.0f - dd8Var.D3);
                zc8 zc8Var = dd8Var.q1;
                if (zc8Var != null) {
                    f2 = ((ujb) zc8Var).d.W;
                }
                hideInterfaceAlpha = dd8Var.getHideInterfaceAlpha();
                ec8 ec8Var2 = dd8Var.d0;
                if (ec8Var2 != null) {
                    ec8Var2.setAlpha((1.0f - dd8Var.D3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                ImageView imageView3 = dd8Var.n0;
                if (imageView3 != null) {
                    imageView3.setAlpha((1.0f - dd8Var.D3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                ec8 ec8Var3 = dd8Var.p0;
                if (ec8Var3 != null) {
                    ec8Var3.setAlpha((1.0f - dd8Var.D3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                wb8 wb8Var = dd8Var.B1;
                if (wb8Var != null) {
                    wb8Var.setAlpha(1.0f - dd8Var.D3);
                    dd8Var.invalidate();
                }
                dd8Var.C0.invalidate();
                return;
        }
    }
}
