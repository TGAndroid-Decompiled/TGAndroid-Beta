package defpackage;

import android.view.ViewPropertyAnimator;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class jc2 extends kb {
    public final pga x;

    public jc2(pga pgaVar, pga pgaVar2) {
        super(pgaVar2);
        this.x = pgaVar;
    }

    @Override
    public final boolean b() {
        boolean z;
        boolean z2;
        nc2 nc2Var = (nc2) this.x.c;
        yw5 parentLayout = nc2Var.getParentLayout();
        z = ((e) nc2Var).inPreviewMode;
        if (!z && !an.S1()) {
            z2 = ((e) nc2Var).inBubbleMode;
            if (!z2 && !an.E && parentLayout != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e(float f, float f2, boolean z) {
        nc2 nc2Var = (nc2) this.x.c;
        if (nc2Var.getParentLayout() != null) {
            boolean z2 = ((ActionBarLayout) nc2Var.getParentLayout()).n;
        }
    }

    @Override
    public final void g(boolean z) {
        float f;
        nc2 nc2Var = (nc2) this.x.c;
        nc2Var.w.setVisibility(0);
        ViewPropertyAnimator animate = nc2Var.w.animate();
        if (!z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animate.alpha(f).withEndAction(new lfe((byte) 10, this, z)).start();
    }
}
