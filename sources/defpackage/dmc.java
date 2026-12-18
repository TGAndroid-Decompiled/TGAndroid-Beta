package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
public final class dmc extends sn9 {
    public final rmc a;

    public dmc(rmc rmcVar) {
        this.a = rmcVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        rmc rmcVar = this.a;
        cmc cmcVar = rmcVar.F1;
        if (i == 0) {
            rmcVar.E1 = false;
        } else if (i != 2) {
            return;
        }
        if (rmcVar.B0(false) > 0.0f && rmcVar.B0(false) < cm.M(96.0f) && cmcVar.canScrollVertically(1) && rmcVar.E0()) {
            rmcVar.E1 = true;
            cmcVar.C0(0, (int) rmcVar.B0(false), null);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        float f;
        rmc rmcVar = this.a;
        rmcVar.b.invalidate();
        boolean canScrollVertically = rmcVar.F1.canScrollVertically(1);
        View view = rmcVar.J1;
        Boolean bool = rmcVar.P1;
        if (bool != null && bool.booleanValue() == canScrollVertically) {
            return;
        }
        rmcVar.P1 = Boolean.valueOf(canScrollVertically);
        view.animate().cancel();
        ViewPropertyAnimator animate = view.animate();
        if (canScrollVertically) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        wz8.u(animate.alpha(f), i83.h, 320L);
    }
}
