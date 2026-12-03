package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
public final class jda extends fd9 {
    public final ly1 a;

    public jda(ly1 ly1Var) {
        this.a = ly1Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        float f;
        ly1 ly1Var = this.a;
        View view = ly1Var.u;
        if (ly1Var.w.H0() != 0) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = ly1Var.x;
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
        ly1Var.x = Boolean.valueOf(z);
    }
}
