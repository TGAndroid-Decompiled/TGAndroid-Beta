package defpackage;

import android.view.ViewPropertyAnimator;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class ia2 extends jb {
    public final ku x;

    public ia2(ku kuVar, ku kuVar2) {
        super(kuVar2);
        this.x = kuVar;
    }

    @Override
    public final boolean b() {
        boolean z;
        boolean z2;
        ma2 ma2Var = (ma2) this.x.c;
        fp5 parentLayout = ma2Var.getParentLayout();
        z = ((e) ma2Var).inPreviewMode;
        if (!z && !ul.Q1()) {
            z2 = ((e) ma2Var).inBubbleMode;
            if (!z2 && !ul.E && parentLayout != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e(float f, float f2, boolean z) {
        ma2 ma2Var = (ma2) this.x.c;
        if (ma2Var.getParentLayout() != null) {
            boolean z2 = ((ActionBarLayout) ma2Var.getParentLayout()).n;
        }
    }

    @Override
    public final void g(boolean z) {
        float f;
        ma2 ma2Var = (ma2) this.x.c;
        ma2Var.w.setVisibility(0);
        ViewPropertyAnimator animate = ma2Var.w.animate();
        if (!z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animate.alpha(f).withEndAction(new tic((byte) 10, this, z)).start();
    }
}
