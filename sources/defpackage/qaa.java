package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
public final class qaa extends na9 {
    public final jy1 a;

    public qaa(jy1 jy1Var) {
        this.a = jy1Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        float f;
        jy1 jy1Var = this.a;
        View view = jy1Var.u;
        if (jy1Var.w.H0() != 0) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = jy1Var.x;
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
        jy1Var.x = Boolean.valueOf(z);
    }
}
