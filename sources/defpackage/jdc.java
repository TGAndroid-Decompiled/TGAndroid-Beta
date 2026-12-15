package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
public final class jdc extends ug9 {
    public final xdc a;

    public jdc(xdc xdcVar) {
        this.a = xdcVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        xdc xdcVar = this.a;
        idc idcVar = xdcVar.C1;
        if (i == 0) {
            xdcVar.B1 = false;
        } else if (i != 2) {
            return;
        }
        if (xdcVar.B0(false) > 0.0f && xdcVar.B0(false) < bm.M(96.0f) && idcVar.canScrollVertically(1) && xdcVar.E0()) {
            xdcVar.B1 = true;
            idcVar.B0(0, (int) xdcVar.B0(false), null);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        float f;
        xdc xdcVar = this.a;
        xdcVar.b.invalidate();
        boolean canScrollVertically = xdcVar.C1.canScrollVertically(1);
        View view = xdcVar.G1;
        Boolean bool = xdcVar.M1;
        if (bool != null && bool.booleanValue() == canScrollVertically) {
            return;
        }
        xdcVar.M1 = Boolean.valueOf(canScrollVertically);
        view.animate().cancel();
        ViewPropertyAnimator animate = view.animate();
        if (canScrollVertically) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ct8.u(animate.alpha(f), f73.h, 320L);
    }
}
