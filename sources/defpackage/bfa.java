package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
public final class bfa extends ue9 {
    public final py1 a;

    public bfa(py1 py1Var) {
        this.a = py1Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        float f;
        py1 py1Var = this.a;
        View view = py1Var.v;
        if (py1Var.x.H0() != 0) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = py1Var.y;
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
        py1Var.y = Boolean.valueOf(z);
    }
}
