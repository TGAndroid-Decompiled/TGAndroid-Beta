package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
public final class b7c extends kb9 {
    public final p7c a;

    public b7c(p7c p7cVar) {
        this.a = p7cVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        p7c p7cVar = this.a;
        a7c a7cVar = p7cVar.G1;
        if (i == 0) {
            p7cVar.F1 = false;
        } else if (i != 2) {
            return;
        }
        if (p7cVar.G0(false) > 0.0f && p7cVar.G0(false) < hl.M(96.0f) && a7cVar.canScrollVertically(1) && p7cVar.J0()) {
            p7cVar.F1 = true;
            a7cVar.z0(0, (int) p7cVar.G0(false), null);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        float f;
        p7c p7cVar = this.a;
        p7cVar.b.invalidate();
        boolean canScrollVertically = p7cVar.G1.canScrollVertically(1);
        View view = p7cVar.K1;
        Boolean bool = p7cVar.Q1;
        if (bool != null && bool.booleanValue() == canScrollVertically) {
            return;
        }
        p7cVar.Q1 = Boolean.valueOf(canScrollVertically);
        view.animate().cancel();
        ViewPropertyAnimator animate = view.animate();
        if (canScrollVertically) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        tn8.t(animate.alpha(f), v43.h, 320L);
    }
}
