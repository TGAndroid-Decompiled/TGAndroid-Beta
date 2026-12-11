package defpackage;

import android.view.ViewPropertyAnimator;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class ka2 extends jb {
    public final f6a x;

    public ka2(f6a f6aVar, f6a f6aVar2) {
        super(f6aVar2);
        this.x = f6aVar;
    }

    @Override
    public final boolean b() {
        boolean z;
        boolean z2;
        oa2 oa2Var = (oa2) this.x.c;
        iq5 parentLayout = oa2Var.getParentLayout();
        z = ((e) oa2Var).inPreviewMode;
        if (!z && !am.R1()) {
            z2 = ((e) oa2Var).inBubbleMode;
            if (!z2 && !am.E && parentLayout != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e(float f, float f2, boolean z) {
        oa2 oa2Var = (oa2) this.x.c;
        if (oa2Var.getParentLayout() != null) {
            boolean z2 = ((ActionBarLayout) oa2Var.getParentLayout()).n;
        }
    }

    @Override
    public final void g(boolean z) {
        float f;
        oa2 oa2Var = (oa2) this.x.c;
        oa2Var.w.setVisibility(0);
        ViewPropertyAnimator animate = oa2Var.w.animate();
        if (!z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animate.alpha(f).withEndAction(new cjc((byte) 10, this, z)).start();
    }
}
