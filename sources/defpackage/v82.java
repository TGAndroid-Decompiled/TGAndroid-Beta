package defpackage;

import android.view.ViewPropertyAnimator;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class v82 extends gb {
    public final st x;

    public v82(st stVar, st stVar2) {
        super(stVar2);
        this.x = stVar;
    }

    @Override
    public final boolean b() {
        boolean z;
        boolean z2;
        z82 z82Var = (z82) this.x.c;
        vl5 parentLayout = z82Var.getParentLayout();
        z = ((e) z82Var).inPreviewMode;
        if (!z && !gl.P1()) {
            z2 = ((e) z82Var).inBubbleMode;
            if (!z2 && !gl.E && parentLayout != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e(float f, float f2, boolean z) {
        z82 z82Var = (z82) this.x.c;
        if (z82Var.getParentLayout() != null) {
            boolean z2 = ((ActionBarLayout) z82Var.getParentLayout()).n;
        }
    }

    @Override
    public final void g(int i, boolean z) {
        float f;
        z82 z82Var = (z82) this.x.c;
        z82Var.w.setVisibility(0);
        ViewPropertyAnimator animate = z82Var.w.animate();
        if (!z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animate.alpha(f).withEndAction(new odc((byte) 10, this, z)).start();
    }
}
