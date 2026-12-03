package defpackage;

import android.view.ViewPropertyAnimator;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class da2 extends hb {
    public final eu x;

    public da2(eu euVar, eu euVar2) {
        super(euVar2);
        this.x = euVar;
    }

    @Override
    public final boolean b() {
        boolean z;
        boolean z2;
        ha2 ha2Var = (ha2) this.x.c;
        qo5 parentLayout = ha2Var.getParentLayout();
        z = ((e) ha2Var).inPreviewMode;
        if (!z && !ol.P1()) {
            z2 = ((e) ha2Var).inBubbleMode;
            if (!z2 && !ol.E && parentLayout != null) {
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
        animate.alpha(f).withEndAction(new wgc((byte) 10, this, z)).start();
    }
}
