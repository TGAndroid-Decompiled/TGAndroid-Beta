package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
public final class ndc extends xg9 {
    public final bec a;

    public ndc(bec becVar) {
        this.a = becVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        bec becVar = this.a;
        mdc mdcVar = becVar.C1;
        if (i == 0) {
            becVar.B1 = false;
        } else if (i != 2) {
            return;
        }
        if (becVar.B0(false) > 0.0f && becVar.B0(false) < bm.M(96.0f) && mdcVar.canScrollVertically(1) && becVar.E0()) {
            becVar.B1 = true;
            mdcVar.B0(0, (int) becVar.B0(false), null);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        float f;
        bec becVar = this.a;
        becVar.b.invalidate();
        boolean canScrollVertically = becVar.C1.canScrollVertically(1);
        View view = becVar.G1;
        Boolean bool = becVar.M1;
        if (bool != null && bool.booleanValue() == canScrollVertically) {
            return;
        }
        becVar.M1 = Boolean.valueOf(canScrollVertically);
        view.animate().cancel();
        ViewPropertyAnimator animate = view.animate();
        if (canScrollVertically) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ft8.u(animate.alpha(f), f73.h, 320L);
    }
}
