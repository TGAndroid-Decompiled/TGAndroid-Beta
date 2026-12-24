package defpackage;

import android.graphics.Point;
import android.view.View;
import java.util.ArrayList;
public final class pk3 implements tj5, sh9 {
    public final om3 a;

    public pk3(om3 om3Var) {
        this.a = om3Var;
    }

    @Override
    public final void a(uj5 uj5Var, long j) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(dn7.a(-j, 0L));
        om3 om3Var = this.a;
        im3 im3Var = om3Var.E2;
        if (om3Var.D2) {
            om3Var.removeSelfFromStack();
        }
        im3Var.r(om3Var, arrayList, null, true, om3Var.L2, om3Var.M2, om3Var.N2, null);
    }

    @Override
    public final boolean mo14f(float f, float f2, int i, View view) {
        boolean z = view instanceof d69;
        om3 om3Var = this.a;
        if (z) {
            d69 d69Var = (d69) view;
            if (d69Var.o0) {
                om3Var.j5(d69Var.getDialogId(), view);
                return true;
            }
        }
        ul3 ul3Var = om3Var.D0;
        r6a r6aVar = ul3Var.b0;
        return om3Var.E4(view, i, f, ul3Var.e0);
    }

    @Override
    public final void g() {
        Point point = bm.q;
        if (point.x > point.y) {
            this.a.finishPreviewFragment();
        }
    }

    @Override
    public final void m(float f) {
        Point point = bm.q;
        if (point.x > point.y) {
            this.a.movePreviewFragment(f);
        }
    }
}
