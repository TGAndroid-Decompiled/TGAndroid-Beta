package defpackage;

import android.graphics.Point;
import android.view.View;
import java.util.ArrayList;
public final class tj3 implements qg5, cc9 {
    public final rl3 a;

    public tj3(rl3 rl3Var) {
        this.a = rl3Var;
    }

    @Override
    public final void a(rg5 rg5Var, long j) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(nj7.a(-j, 0L));
        rl3 rl3Var = this.a;
        ll3 ll3Var = rl3Var.E2;
        if (rl3Var.D2) {
            rl3Var.removeSelfFromStack();
        }
        ll3Var.r(rl3Var, arrayList, null, true, rl3Var.L2, rl3Var.M2, rl3Var.N2, null);
    }

    @Override
    public final void g() {
        Point point = ol.q;
        if (point.x > point.y) {
            this.a.finishPreviewFragment();
        }
    }

    @Override
    public final boolean mo17h(float f, float f2, int i, View view) {
        boolean z = view instanceof k09;
        rl3 rl3Var = this.a;
        if (z) {
            k09 k09Var = (k09) view;
            if (k09Var.p0) {
                rl3Var.i5(k09Var.getDialogId(), view);
                return true;
            }
        }
        yk3 yk3Var = rl3Var.D0;
        r1a r1aVar = yk3Var.b0;
        return rl3Var.D4(view, i, f, yk3Var.e0);
    }

    @Override
    public final void l(float f) {
        Point point = ol.q;
        if (point.x > point.y) {
            this.a.movePreviewFragment(f);
        }
    }
}
