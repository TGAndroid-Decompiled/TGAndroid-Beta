package defpackage;

import android.view.ViewPropertyAnimator;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class na2 extends kb {
    public final p7a x;

    public na2(p7a p7aVar, p7a p7aVar2) {
        super(p7aVar2);
        this.x = p7aVar;
    }

    @Override
    public final boolean b() {
        boolean z;
        boolean z2;
        ra2 ra2Var = (ra2) this.x.c;
        ir5 parentLayout = ra2Var.getParentLayout();
        z = ((e) ra2Var).inPreviewMode;
        if (!z && !bm.R1()) {
            z2 = ((e) ra2Var).inBubbleMode;
            if (!z2 && !bm.E && parentLayout != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e(float f, float f2, boolean z) {
        ra2 ra2Var = (ra2) this.x.c;
        if (ra2Var.getParentLayout() != null) {
            boolean z2 = ((ActionBarLayout) ra2Var.getParentLayout()).n;
        }
    }

    @Override
    public final void g(boolean z) {
        float f;
        ra2 ra2Var = (ra2) this.x.c;
        ra2Var.w.setVisibility(0);
        ViewPropertyAnimator animate = ra2Var.w.animate();
        if (!z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animate.alpha(f).withEndAction(new glc((byte) 10, this, z)).start();
    }
}
