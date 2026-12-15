package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
public final class cdc extends rg9 {
    public final qdc a;

    public cdc(qdc qdcVar) {
        this.a = qdcVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        qdc qdcVar = this.a;
        bdc bdcVar = qdcVar.C1;
        if (i == 0) {
            qdcVar.B1 = false;
        } else if (i != 2) {
            return;
        }
        if (qdcVar.B0(false) > 0.0f && qdcVar.B0(false) < bm.M(96.0f) && bdcVar.canScrollVertically(1) && qdcVar.E0()) {
            qdcVar.B1 = true;
            bdcVar.B0(0, (int) qdcVar.B0(false), null);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        float f;
        qdc qdcVar = this.a;
        qdcVar.b.invalidate();
        boolean canScrollVertically = qdcVar.C1.canScrollVertically(1);
        View view = qdcVar.G1;
        Boolean bool = qdcVar.M1;
        if (bool != null && bool.booleanValue() == canScrollVertically) {
            return;
        }
        qdcVar.M1 = Boolean.valueOf(canScrollVertically);
        view.animate().cancel();
        ViewPropertyAnimator animate = view.animate();
        if (canScrollVertically) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        zs8.u(animate.alpha(f), f73.h, 320L);
    }
}
