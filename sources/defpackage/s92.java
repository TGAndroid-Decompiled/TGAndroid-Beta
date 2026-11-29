package defpackage;

import android.view.ViewPropertyAnimator;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class s92 extends hb {
    public final su x;

    public s92(su suVar, su suVar2) {
        super(suVar2);
        this.x = suVar;
    }

    @Override
    public final boolean b() {
        boolean z;
        boolean z2;
        w92 w92Var = (w92) this.x.c;
        qm5 parentLayout = w92Var.getParentLayout();
        z = ((e) w92Var).inPreviewMode;
        if (!z && !hm.O1()) {
            z2 = ((e) w92Var).inBubbleMode;
            if (!z2 && !hm.E && parentLayout != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e(float f, float f2, boolean z) {
        w92 w92Var = (w92) this.x.c;
        if (w92Var.getParentLayout() != null) {
            boolean z2 = ((ActionBarLayout) w92Var.getParentLayout()).n;
        }
    }

    @Override
    public final void g(int i, boolean z) {
        float f;
        w92 w92Var = (w92) this.x.c;
        w92Var.w.setVisibility(0);
        ViewPropertyAnimator animate = w92Var.w.animate();
        if (!z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animate.alpha(f).withEndAction(new zdc((byte) 10, this, z)).start();
    }
}
