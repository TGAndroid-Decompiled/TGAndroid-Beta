package defpackage;

import android.view.ViewPropertyAnimator;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class q92 extends gb {
    public final rt x;

    public q92(rt rtVar, rt rtVar2) {
        super(rtVar2);
        this.x = rtVar;
    }

    @Override
    public final boolean b() {
        boolean z;
        boolean z2;
        u92 u92Var = (u92) this.x.c;
        xn5 parentLayout = u92Var.getParentLayout();
        z = ((e) u92Var).inPreviewMode;
        if (!z && !gl.P1()) {
            z2 = ((e) u92Var).inBubbleMode;
            if (!z2 && !gl.E && parentLayout != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e(float f, float f2, boolean z) {
        u92 u92Var = (u92) this.x.c;
        if (u92Var.getParentLayout() != null) {
            boolean z2 = ((ActionBarLayout) u92Var.getParentLayout()).n;
        }
    }

    @Override
    public final void g(boolean z) {
        float f;
        u92 u92Var = (u92) this.x.c;
        u92Var.w.setVisibility(0);
        ViewPropertyAnimator animate = u92Var.w.animate();
        if (!z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animate.alpha(f).withEndAction(new agc((byte) 10, this, z)).start();
    }
}
