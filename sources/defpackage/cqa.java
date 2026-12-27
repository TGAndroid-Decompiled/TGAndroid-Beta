package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
public final class cqa extends fp9 {
    public final f02 a;

    public cqa(f02 f02Var) {
        this.a = f02Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        float f;
        f02 f02Var = this.a;
        View view = f02Var.v;
        if (f02Var.x.H0() != 0) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = f02Var.y;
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
        f02Var.y = Boolean.valueOf(z);
    }
}
