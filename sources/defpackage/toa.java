package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
public final class toa extends sn9 {
    public final oz1 a;

    public toa(oz1 oz1Var) {
        this.a = oz1Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        float f;
        oz1 oz1Var = this.a;
        View view = oz1Var.v;
        if (oz1Var.x.H0() != 0) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = oz1Var.y;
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
        oz1Var.y = Boolean.valueOf(z);
    }
}
