package defpackage;

import android.view.ViewPropertyAnimator;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class qb2 extends kb {
    public final gfa x;

    public qb2(gfa gfaVar, gfa gfaVar2) {
        super(gfaVar2);
        this.x = gfaVar;
    }

    @Override
    public final boolean b() {
        boolean z;
        boolean z2;
        ub2 ub2Var = (ub2) this.x.c;
        aw5 parentLayout = ub2Var.getParentLayout();
        z = ((e) ub2Var).inPreviewMode;
        if (!z && !cm.R1()) {
            z2 = ((e) ub2Var).inBubbleMode;
            if (!z2 && !cm.E && parentLayout != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e(float f, float f2, boolean z) {
        ub2 ub2Var = (ub2) this.x.c;
        if (ub2Var.getParentLayout() != null) {
            boolean z2 = ((ActionBarLayout) ub2Var.getParentLayout()).n;
        }
    }

    @Override
    public final void g(boolean z) {
        float f;
        ub2 ub2Var = (ub2) this.x.c;
        ub2Var.w.setVisibility(0);
        ViewPropertyAnimator animate = ub2Var.w.animate();
        if (!z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animate.alpha(f).withEndAction(new ytc((byte) 10, this, z)).start();
    }
}
