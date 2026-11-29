package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
public final class e6c extends na9 {
    public final s6c a;

    public e6c(s6c s6cVar) {
        this.a = s6cVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        s6c s6cVar = this.a;
        d6c d6cVar = s6cVar.G1;
        if (i == 0) {
            s6cVar.F1 = false;
        } else if (i != 2) {
            return;
        }
        if (s6cVar.G0(false) > 0.0f && s6cVar.G0(false) < hm.L(96.0f) && d6cVar.canScrollVertically(1) && s6cVar.J0()) {
            s6cVar.F1 = true;
            d6cVar.y0(0, (int) s6cVar.G0(false), null);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        float f;
        s6c s6cVar = this.a;
        s6cVar.b.invalidate();
        boolean canScrollVertically = s6cVar.G1.canScrollVertically(1);
        View view = s6cVar.K1;
        Boolean bool = s6cVar.Q1;
        if (bool != null && bool.booleanValue() == canScrollVertically) {
            return;
        }
        s6cVar.Q1 = Boolean.valueOf(canScrollVertically);
        view.animate().cancel();
        ViewPropertyAnimator animate = view.animate();
        if (canScrollVertically) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        um8.t(animate.alpha(f), r53.h, 320L);
    }
}
