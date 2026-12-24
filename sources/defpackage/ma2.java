package defpackage;

import android.view.ViewPropertyAnimator;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class ma2 extends kb {
    public final k9a x;

    public ma2(k9a k9aVar, k9a k9aVar2) {
        super(k9aVar2);
        this.x = k9aVar;
    }

    @Override
    public final boolean b() {
        boolean z;
        boolean z2;
        qa2 qa2Var = (qa2) this.x.c;
        tr5 parentLayout = qa2Var.getParentLayout();
        z = ((e) qa2Var).inPreviewMode;
        if (!z && !bm.S1()) {
            z2 = ((e) qa2Var).inBubbleMode;
            if (!z2 && !bm.E && parentLayout != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e(float f, float f2, boolean z) {
        qa2 qa2Var = (qa2) this.x.c;
        if (qa2Var.getParentLayout() != null) {
            boolean z2 = ((ActionBarLayout) qa2Var.getParentLayout()).n;
        }
    }

    @Override
    public final void g(boolean z) {
        float f;
        qa2 qa2Var = (qa2) this.x.c;
        qa2Var.w.setVisibility(0);
        ViewPropertyAnimator animate = qa2Var.w.animate();
        if (!z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animate.alpha(f).withEndAction(new ync((byte) 10, this, z)).start();
    }
}
