package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
public final class qca extends lc9 {
    public final xx1 a;

    public qca(xx1 xx1Var) {
        this.a = xx1Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        float f;
        xx1 xx1Var = this.a;
        View view = xx1Var.u;
        if (xx1Var.w.H0() != 0) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = xx1Var.x;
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
        xx1Var.x = Boolean.valueOf(z);
    }
}
