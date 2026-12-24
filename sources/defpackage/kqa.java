package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
public final class kqa extends lp9 {
    public final m02 a;

    public kqa(m02 m02Var) {
        this.a = m02Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        float f;
        m02 m02Var = this.a;
        View view = m02Var.v;
        if (m02Var.x.H0() != 0) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = m02Var.y;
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
        m02Var.y = Boolean.valueOf(z);
    }
}
