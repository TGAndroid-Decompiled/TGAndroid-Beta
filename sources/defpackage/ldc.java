package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
public final class ldc extends vg9 {
    public final zdc a;

    public ldc(zdc zdcVar) {
        this.a = zdcVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        zdc zdcVar = this.a;
        kdc kdcVar = zdcVar.C1;
        if (i == 0) {
            zdcVar.B1 = false;
        } else if (i != 2) {
            return;
        }
        if (zdcVar.B0(false) > 0.0f && zdcVar.B0(false) < bm.M(96.0f) && kdcVar.canScrollVertically(1) && zdcVar.E0()) {
            zdcVar.B1 = true;
            kdcVar.B0(0, (int) zdcVar.B0(false), null);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        float f;
        zdc zdcVar = this.a;
        zdcVar.b.invalidate();
        boolean canScrollVertically = zdcVar.C1.canScrollVertically(1);
        View view = zdcVar.G1;
        Boolean bool = zdcVar.M1;
        if (bool != null && bool.booleanValue() == canScrollVertically) {
            return;
        }
        zdcVar.M1 = Boolean.valueOf(canScrollVertically);
        view.animate().cancel();
        ViewPropertyAnimator animate = view.animate();
        if (canScrollVertically) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        dt8.u(animate.alpha(f), f73.h, 320L);
    }
}
