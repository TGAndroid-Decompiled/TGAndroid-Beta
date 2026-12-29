package defpackage;

import android.view.ViewPropertyAnimator;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class ia2 extends ib {
    public final p8a x;

    public ia2(p8a p8aVar, p8a p8aVar2) {
        super(p8aVar2);
        this.x = p8aVar;
    }

    @Override
    public final boolean b() {
        ma2 ma2Var = (ma2) this.x.c;
        lr5 parentLayout = ma2Var.getParentLayout();
        if (!ma2.h0(ma2Var) && !nm.S1() && !ma2.i0(ma2Var) && !nm.E && parentLayout != null) {
            return true;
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
        animate.alpha(f).withEndAction(new s9f(this, z, (byte) 10)).start();
    }
}
