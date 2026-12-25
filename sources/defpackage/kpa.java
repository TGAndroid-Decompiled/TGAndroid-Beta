package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
public final class kpa extends lo9 {
    public final k02 a;

    public kpa(k02 k02Var) {
        this.a = k02Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        float f;
        k02 k02Var = this.a;
        View view = k02Var.v;
        if (k02Var.x.H0() != 0) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = k02Var.y;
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
        k02Var.y = Boolean.valueOf(z);
    }
}
