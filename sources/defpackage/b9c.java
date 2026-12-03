package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
public final class b9c extends fd9 {
    public final p9c a;

    public b9c(p9c p9cVar) {
        this.a = p9cVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        p9c p9cVar = this.a;
        a9c a9cVar = p9cVar.C1;
        if (i == 0) {
            p9cVar.B1 = false;
        } else if (i != 2) {
            return;
        }
        if (p9cVar.A0(false) > 0.0f && p9cVar.A0(false) < pl.M(96.0f) && a9cVar.canScrollVertically(1) && p9cVar.D0()) {
            p9cVar.B1 = true;
            a9cVar.A0(0, (int) p9cVar.A0(false), null);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        float f;
        p9c p9cVar = this.a;
        p9cVar.b.invalidate();
        boolean canScrollVertically = p9cVar.C1.canScrollVertically(1);
        View view = p9cVar.G1;
        Boolean bool = p9cVar.M1;
        if (bool != null && bool.booleanValue() == canScrollVertically) {
            return;
        }
        p9cVar.M1 = Boolean.valueOf(canScrollVertically);
        view.animate().cancel();
        ViewPropertyAnimator animate = view.animate();
        if (canScrollVertically) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        op8.t(animate.alpha(f), k63.h, 320L);
    }
}
