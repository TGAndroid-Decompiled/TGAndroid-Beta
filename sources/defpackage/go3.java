package defpackage;

import android.graphics.Point;
import android.view.View;
import java.util.ArrayList;
public final class go3 implements ep5, ln9 {
    public final eq3 a;

    public go3(eq3 eq3Var) {
        this.a = eq3Var;
    }

    @Override
    public final void a(fp5 fp5Var, long j) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(ps7.a(-j, 0L));
        eq3 eq3Var = this.a;
        yp3 yp3Var = eq3Var.H2;
        if (eq3Var.G2) {
            eq3Var.removeSelfFromStack();
        }
        yp3Var.t(eq3Var, arrayList, null, true, eq3Var.O2, eq3Var.P2, eq3Var.Q2, null);
    }

    @Override
    public final void e() {
        Point point = cn.q;
        if (point.x > point.y) {
            this.a.finishPreviewFragment();
        }
    }

    @Override
    public final boolean mo10f(float f, float f2, int i, View view) {
        boolean z = view instanceof ub9;
        eq3 eq3Var = this.a;
        if (z) {
            ub9 ub9Var = (ub9) view;
            if (ub9Var.r0) {
                eq3Var.q5(ub9Var.getDialogId(), view);
                return true;
            }
        }
        lp3 lp3Var = eq3Var.G0;
        bda bdaVar = lp3Var.e0;
        return eq3Var.L4(view, i, f, lp3Var.h0);
    }

    @Override
    public final void j(float f) {
        Point point = cn.q;
        if (point.x > point.y) {
            this.a.movePreviewFragment(f);
        }
    }
}
