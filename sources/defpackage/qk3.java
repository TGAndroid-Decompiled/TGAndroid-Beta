package defpackage;

import android.graphics.Point;
import android.view.View;
import java.util.ArrayList;
public final class qk3 implements fj5, uf9 {
    public final om3 a;

    public qk3(om3 om3Var) {
        this.a = om3Var;
    }

    @Override
    public final void a(gj5 gj5Var, long j) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(yl7.a(-j, 0L));
        om3 om3Var = this.a;
        im3 im3Var = om3Var.E2;
        if (om3Var.D2) {
            om3Var.removeSelfFromStack();
        }
        im3Var.r(om3Var, arrayList, null, true, om3Var.L2, om3Var.M2, om3Var.N2, null);
    }

    @Override
    public final void e() {
        Point point = bm.q;
        if (point.x > point.y) {
            this.a.finishPreviewFragment();
        }
    }

    @Override
    public final boolean mo4g(float f, float f2, int i, View view) {
        boolean z = view instanceof g49;
        om3 om3Var = this.a;
        if (z) {
            g49 g49Var = (g49) view;
            if (g49Var.o0) {
                om3Var.j5(g49Var.getDialogId(), view);
                return true;
            }
        }
        vl3 vl3Var = om3Var.D0;
        wc9 wc9Var = vl3Var.b0;
        return om3Var.E4(view, i, f, vl3Var.e0);
    }

    @Override
    public final void h(float f) {
        Point point = bm.q;
        if (point.x > point.y) {
            this.a.movePreviewFragment(f);
        }
    }
}
