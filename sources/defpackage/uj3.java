package defpackage;

import android.graphics.Point;
import android.view.View;
import java.util.ArrayList;
public final class uj3 implements sg5, dc9 {
    public final sl3 a;

    public uj3(sl3 sl3Var) {
        this.a = sl3Var;
    }

    @Override
    public final void a(tg5 tg5Var, long j) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(oj7.a(-j, 0L));
        sl3 sl3Var = this.a;
        ml3 ml3Var = sl3Var.E2;
        if (sl3Var.D2) {
            sl3Var.removeSelfFromStack();
        }
        ml3Var.r(sl3Var, arrayList, null, true, sl3Var.L2, sl3Var.M2, sl3Var.N2, null);
    }

    @Override
    public final void g() {
        Point point = pl.q;
        if (point.x > point.y) {
            this.a.finishPreviewFragment();
        }
    }

    @Override
    public final boolean mo17h(float f, float f2, int i, View view) {
        boolean z = view instanceof m09;
        sl3 sl3Var = this.a;
        if (z) {
            m09 m09Var = (m09) view;
            if (m09Var.p0) {
                sl3Var.i5(m09Var.getDialogId(), view);
                return true;
            }
        }
        zk3 zk3Var = sl3Var.D0;
        s1a s1aVar = zk3Var.b0;
        return sl3Var.D4(view, i, f, zk3Var.e0);
    }

    @Override
    public final void l(float f) {
        Point point = pl.q;
        if (point.x > point.y) {
            this.a.movePreviewFragment(f);
        }
    }
}
