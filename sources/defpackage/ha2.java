package defpackage;

import android.view.ViewPropertyAnimator;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class ha2 extends ib {
    public final u6a x;

    public ha2(u6a u6aVar, u6a u6aVar2) {
        super(u6aVar2);
        this.x = u6aVar;
    }

    @Override
    public final boolean b() {
        la2 la2Var = (la2) this.x.c;
        jr5 parentLayout = la2Var.getParentLayout();
        if (!la2.h0(la2Var) && !nm.S1() && !la2.i0(la2Var) && !nm.E && parentLayout != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void e(float f, float f2, boolean z) {
        la2 la2Var = (la2) this.x.c;
        if (la2Var.getParentLayout() != null) {
            boolean z2 = ((ActionBarLayout) la2Var.getParentLayout()).n;
        }
    }

    @Override
    public final void g(boolean z) {
        float f;
        la2 la2Var = (la2) this.x.c;
        la2Var.w.setVisibility(0);
        ViewPropertyAnimator animate = la2Var.w.animate();
        if (!z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animate.alpha(f).withEndAction(new a6f(this, z, (byte) 10)).start();
    }
}
