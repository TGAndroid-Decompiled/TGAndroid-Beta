package defpackage;

import android.view.ViewPropertyAnimator;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class b92 extends kb {
    public final o2a x;

    public b92(o2a o2aVar, o2a o2aVar2) {
        super(o2aVar2);
        this.x = o2aVar;
    }

    @Override
    public final boolean b() {
        f92 f92Var = (f92) this.x.c;
        fo5 parentLayout = f92Var.getParentLayout();
        if (!f92.e0(f92Var) && !pm.S1() && !f92.f0(f92Var) && !pm.E && parentLayout != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void e(float f, float f2, boolean z) {
        f92 f92Var = (f92) this.x.c;
        if (f92Var.getParentLayout() != null) {
            boolean z2 = ((ActionBarLayout) f92Var.getParentLayout()).n;
        }
    }

    @Override
    public final void g(boolean z) {
        float f;
        f92 f92Var = (f92) this.x.c;
        f92Var.w.setVisibility(0);
        ViewPropertyAnimator animate = f92Var.w.animate();
        if (!z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animate.alpha(f).withEndAction(new yhf(this, z, (byte) 10)).start();
    }
}
