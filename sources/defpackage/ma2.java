package defpackage;

import android.view.ViewPropertyAnimator;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class ma2 extends kb {
    public final pu x;

    public ma2(pu puVar, pu puVar2) {
        super(puVar2);
        this.x = puVar;
    }

    @Override
    public final boolean b() {
        boolean z;
        boolean z2;
        qa2 qa2Var = (qa2) this.x.c;
        jq5 parentLayout = qa2Var.getParentLayout();
        z = ((e) qa2Var).inPreviewMode;
        if (!z && !bm.R1()) {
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
        animate.alpha(f).withEndAction(new mjc((byte) 10, this, z)).start();
    }
}
