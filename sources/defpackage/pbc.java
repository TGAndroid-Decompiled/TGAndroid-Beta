package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
public final class pbc extends yf9 {
    public final dcc a;

    public pbc(dcc dccVar) {
        this.a = dccVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        dcc dccVar = this.a;
        obc obcVar = dccVar.C1;
        if (i == 0) {
            dccVar.B1 = false;
        } else if (i != 2) {
            return;
        }
        if (dccVar.B0(false) > 0.0f && dccVar.B0(false) < bm.M(96.0f) && obcVar.canScrollVertically(1) && dccVar.E0()) {
            dccVar.B1 = true;
            obcVar.A0(0, (int) dccVar.B0(false), null);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        float f;
        dcc dccVar = this.a;
        dccVar.b.invalidate();
        boolean canScrollVertically = dccVar.C1.canScrollVertically(1);
        View view = dccVar.G1;
        Boolean bool = dccVar.M1;
        if (bool != null && bool.booleanValue() == canScrollVertically) {
            return;
        }
        dccVar.M1 = Boolean.valueOf(canScrollVertically);
        view.animate().cancel();
        ViewPropertyAnimator animate = view.animate();
        if (canScrollVertically) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        js8.t(animate.alpha(f), t63.h, 320L);
    }
}
