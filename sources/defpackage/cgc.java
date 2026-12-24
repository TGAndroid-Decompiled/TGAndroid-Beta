package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
public final class cgc extends si9 {
    public final qgc a;

    public cgc(qgc qgcVar) {
        this.a = qgcVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        qgc qgcVar = this.a;
        bgc bgcVar = qgcVar.C1;
        if (i == 0) {
            qgcVar.B1 = false;
        } else if (i != 2) {
            return;
        }
        if (qgcVar.C0(false) > 0.0f && qgcVar.C0(false) < bm.M(96.0f) && bgcVar.canScrollVertically(1) && qgcVar.F0()) {
            qgcVar.B1 = true;
            bgcVar.C0(0, (int) qgcVar.C0(false), null);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        float f;
        qgc qgcVar = this.a;
        qgcVar.b.invalidate();
        boolean canScrollVertically = qgcVar.C1.canScrollVertically(1);
        View view = qgcVar.G1;
        Boolean bool = qgcVar.M1;
        if (bool != null && bool.booleanValue() == canScrollVertically) {
            return;
        }
        qgcVar.M1 = Boolean.valueOf(canScrollVertically);
        view.animate().cancel();
        ViewPropertyAnimator animate = view.animate();
        if (canScrollVertically) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        vu8.u(animate.alpha(f), a73.h, 320L);
    }
}
