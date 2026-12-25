package defpackage;

import android.view.ViewPropertyAnimator;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class pc2 extends kb {
    public final xfa x;

    public pc2(xfa xfaVar, xfa xfaVar2) {
        super(xfaVar2);
        this.x = xfaVar;
    }

    @Override
    public final boolean b() {
        boolean z;
        boolean z2;
        tc2 tc2Var = (tc2) this.x.c;
        dx5 parentLayout = tc2Var.getParentLayout();
        z = ((e) tc2Var).inPreviewMode;
        if (!z && !cn.S1()) {
            z2 = ((e) tc2Var).inBubbleMode;
            if (!z2 && !cn.E && parentLayout != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e(float f, float f2, boolean z) {
        tc2 tc2Var = (tc2) this.x.c;
        if (tc2Var.getParentLayout() != null) {
            boolean z2 = ((ActionBarLayout) tc2Var.getParentLayout()).n;
        }
    }

    @Override
    public final void g(boolean z) {
        float f;
        tc2 tc2Var = (tc2) this.x.c;
        tc2Var.w.setVisibility(0);
        ViewPropertyAnimator animate = tc2Var.w.animate();
        if (!z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animate.alpha(f).withEndAction(new xuc((byte) 10, this, z)).start();
    }
}
