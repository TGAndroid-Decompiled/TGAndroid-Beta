package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
public final class jda extends fd9 {
    public final ky1 a;

    public jda(ky1 ky1Var) {
        this.a = ky1Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        float f;
        ky1 ky1Var = this.a;
        View view = ky1Var.u;
        if (ky1Var.w.H0() != 0) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = ky1Var.x;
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
        ky1Var.x = Boolean.valueOf(z);
    }
}
