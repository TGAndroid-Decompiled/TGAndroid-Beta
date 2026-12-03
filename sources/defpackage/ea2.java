package defpackage;

import android.view.ViewPropertyAnimator;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class ea2 extends hb {
    public final fu x;

    public ea2(fu fuVar, fu fuVar2) {
        super(fuVar2);
        this.x = fuVar;
    }

    @Override
    public final boolean b() {
        boolean z;
        boolean z2;
        ia2 ia2Var = (ia2) this.x.c;
        so5 parentLayout = ia2Var.getParentLayout();
        z = ((e) ia2Var).inPreviewMode;
        if (!z && !pl.Q1()) {
            z2 = ((e) ia2Var).inBubbleMode;
            if (!z2 && !pl.E && parentLayout != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e(float f, float f2, boolean z) {
        ia2 ia2Var = (ia2) this.x.c;
        if (ia2Var.getParentLayout() != null) {
            boolean z2 = ((ActionBarLayout) ia2Var.getParentLayout()).n;
        }
    }

    @Override
    public final void g(boolean z) {
        float f;
        ia2 ia2Var = (ia2) this.x.c;
        ia2Var.w.setVisibility(0);
        ViewPropertyAnimator animate = ia2Var.w.animate();
        if (!z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animate.alpha(f).withEndAction(new xgc((byte) 10, this, z)).start();
    }
}
