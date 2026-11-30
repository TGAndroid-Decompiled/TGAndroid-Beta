package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
public final class qba extends kb9 {
    public final lx1 a;

    public qba(lx1 lx1Var) {
        this.a = lx1Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        float f;
        lx1 lx1Var = this.a;
        View view = lx1Var.u;
        if (lx1Var.w.H0() != 0) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = lx1Var.x;
        if (bool != null && z == bool.booleanValue()) {
            return;
        }
        view.animate().cancel();
        ViewPropertyAnimator animate = view.animate();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animate.alpha(f).setDuration(150L).start();
        lx1Var.x = Boolean.valueOf(z);
    }
}
