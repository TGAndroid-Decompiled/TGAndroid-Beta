package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
public final class tga extends rg9 {
    public final qy1 a;

    public tga(qy1 qy1Var) {
        this.a = qy1Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        float f;
        qy1 qy1Var = this.a;
        View view = qy1Var.v;
        if (qy1Var.x.H0() != 0) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = qy1Var.y;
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
        qy1Var.y = Boolean.valueOf(z);
    }
}
