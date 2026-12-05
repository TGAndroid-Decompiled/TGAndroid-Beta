package defpackage;

import android.view.ViewPropertyAnimator;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class da2 extends hb {
    public final fu x;

    public da2(fu fuVar, fu fuVar2) {
        super(fuVar2);
        this.x = fuVar;
    }

    @Override
    public final boolean b() {
        boolean z;
        boolean z2;
        ha2 ha2Var = (ha2) this.x.c;
        zo5 parentLayout = ha2Var.getParentLayout();
        z = ((e) ha2Var).inPreviewMode;
        if (!z && !pl.Q1()) {
            z2 = ((e) ha2Var).inBubbleMode;
            if (!z2 && !pl.E && parentLayout != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e(float f, float f2, boolean z) {
        ha2 ha2Var = (ha2) this.x.c;
        if (ha2Var.getParentLayout() != null) {
            boolean z2 = ((ActionBarLayout) ha2Var.getParentLayout()).n;
        }
    }

    @Override
    public final void g(boolean z) {
        float f;
        ha2 ha2Var = (ha2) this.x.c;
        ha2Var.w.setVisibility(0);
        ViewPropertyAnimator animate = ha2Var.w.animate();
        if (!z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animate.alpha(f).withEndAction(new mic((byte) 10, this, z)).start();
    }
}
