package defpackage;

import android.view.ViewPropertyAnimator;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class rc2 extends kb {
    public final wga x;

    public rc2(wga wgaVar, wga wgaVar2) {
        super(wgaVar2);
        this.x = wgaVar;
    }

    @Override
    public final boolean b() {
        boolean z;
        boolean z2;
        vc2 vc2Var = (vc2) this.x.c;
        hx5 parentLayout = vc2Var.getParentLayout();
        z = ((e) vc2Var).inPreviewMode;
        if (!z && !cn.S1()) {
            z2 = ((e) vc2Var).inBubbleMode;
            if (!z2 && !cn.E && parentLayout != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e(float f, float f2, boolean z) {
        vc2 vc2Var = (vc2) this.x.c;
        if (vc2Var.getParentLayout() != null) {
            boolean z2 = ((ActionBarLayout) vc2Var.getParentLayout()).n;
        }
    }

    @Override
    public final void g(boolean z) {
        float f;
        vc2 vc2Var = (vc2) this.x.c;
        vc2Var.w.setVisibility(0);
        ViewPropertyAnimator animate = vc2Var.w.animate();
        if (!z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animate.alpha(f).withEndAction(new gwc((byte) 10, this, z)).start();
    }
}
