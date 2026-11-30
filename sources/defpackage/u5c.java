package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
public final class u5c extends da9 {
    public final i6c a;

    public u5c(i6c i6cVar) {
        this.a = i6cVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        i6c i6cVar = this.a;
        t5c t5cVar = i6cVar.G1;
        if (i == 0) {
            i6cVar.F1 = false;
        } else if (i != 2) {
            return;
        }
        if (i6cVar.G0(false) > 0.0f && i6cVar.G0(false) < gl.M(96.0f) && t5cVar.canScrollVertically(1) && i6cVar.J0()) {
            i6cVar.F1 = true;
            t5cVar.z0(0, (int) i6cVar.G0(false), null);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        float f;
        i6c i6cVar = this.a;
        i6cVar.b.invalidate();
        boolean canScrollVertically = i6cVar.G1.canScrollVertically(1);
        View view = i6cVar.K1;
        Boolean bool = i6cVar.Q1;
        if (bool != null && bool.booleanValue() == canScrollVertically) {
            return;
        }
        i6cVar.Q1 = Boolean.valueOf(canScrollVertically);
        view.animate().cancel();
        ViewPropertyAnimator animate = view.animate();
        if (canScrollVertically) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        km8.t(animate.alpha(f), t43.h, 320L);
    }
}
