package defpackage;

import android.graphics.Point;
import android.view.View;
import java.util.ArrayList;
public final class dn3 implements bo5, sm9 {
    public final bp3 a;

    public dn3(bp3 bp3Var) {
        this.a = bp3Var;
    }

    @Override
    public final void a(co5 co5Var, long j) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(rr7.a(-j, 0L));
        bp3 bp3Var = this.a;
        vo3 vo3Var = bp3Var.H2;
        if (bp3Var.G2) {
            bp3Var.removeSelfFromStack();
        }
        vo3Var.t(bp3Var, arrayList, null, true, bp3Var.O2, bp3Var.P2, bp3Var.Q2, null);
    }

    @Override
    public final void e() {
        Point point = cm.q;
        if (point.x > point.y) {
            this.a.finishPreviewFragment();
        }
    }

    @Override
    public final boolean mo9f(float f, float f2, int i, View view) {
        boolean z = view instanceof cb9;
        bp3 bp3Var = this.a;
        if (z) {
            cb9 cb9Var = (cb9) view;
            if (cb9Var.r0) {
                bp3Var.q5(cb9Var.getDialogId(), view);
                return true;
            }
        }
        io3 io3Var = bp3Var.G0;
        mca mcaVar = io3Var.e0;
        return bp3Var.L4(view, i, f, io3Var.h0);
    }

    @Override
    public final void j(float f) {
        Point point = cm.q;
        if (point.x > point.y) {
            this.a.movePreviewFragment(f);
        }
    }
}
