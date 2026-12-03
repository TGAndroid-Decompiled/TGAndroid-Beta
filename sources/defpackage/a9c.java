package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
public final class a9c extends ed9 {
    public final o9c a;

    public a9c(o9c o9cVar) {
        this.a = o9cVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        o9c o9cVar = this.a;
        z8c z8cVar = o9cVar.C1;
        if (i == 0) {
            o9cVar.B1 = false;
        } else if (i != 2) {
            return;
        }
        if (o9cVar.A0(false) > 0.0f && o9cVar.A0(false) < ol.M(96.0f) && z8cVar.canScrollVertically(1) && o9cVar.D0()) {
            o9cVar.B1 = true;
            z8cVar.A0(0, (int) o9cVar.A0(false), null);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        float f;
        o9c o9cVar = this.a;
        o9cVar.b.invalidate();
        boolean canScrollVertically = o9cVar.C1.canScrollVertically(1);
        View view = o9cVar.G1;
        Boolean bool = o9cVar.M1;
        if (bool != null && bool.booleanValue() == canScrollVertically) {
            return;
        }
        o9cVar.M1 = Boolean.valueOf(canScrollVertically);
        view.animate().cancel();
        ViewPropertyAnimator animate = view.animate();
        if (canScrollVertically) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        np8.t(animate.alpha(f), j63.h, 320L);
    }
}
