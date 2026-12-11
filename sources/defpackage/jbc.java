package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
public final class jbc extends pf9 {
    public final xbc a;

    public jbc(xbc xbcVar) {
        this.a = xbcVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        xbc xbcVar = this.a;
        ibc ibcVar = xbcVar.C1;
        if (i == 0) {
            xbcVar.B1 = false;
        } else if (i != 2) {
            return;
        }
        if (xbcVar.B0(false) > 0.0f && xbcVar.B0(false) < am.M(96.0f) && ibcVar.canScrollVertically(1) && xbcVar.E0()) {
            xbcVar.B1 = true;
            ibcVar.A0(0, (int) xbcVar.B0(false), null);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        float f;
        xbc xbcVar = this.a;
        xbcVar.b.invalidate();
        boolean canScrollVertically = xbcVar.C1.canScrollVertically(1);
        View view = xbcVar.G1;
        Boolean bool = xbcVar.M1;
        if (bool != null && bool.booleanValue() == canScrollVertically) {
            return;
        }
        xbcVar.M1 = Boolean.valueOf(canScrollVertically);
        view.animate().cancel();
        ViewPropertyAnimator animate = view.animate();
        if (canScrollVertically) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        zr8.t(animate.alpha(f), r63.h, 320L);
    }
}
