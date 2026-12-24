package defpackage;

import android.graphics.Point;
import android.view.View;
import java.util.ArrayList;
public final class io3 implements ip5, lo9 {
    public final gq3 a;

    public io3(gq3 gq3Var) {
        this.a = gq3Var;
    }

    @Override
    public final void a(jp5 jp5Var, long j) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(dt7.a(-j, 0L));
        gq3 gq3Var = this.a;
        aq3 aq3Var = gq3Var.H2;
        if (gq3Var.G2) {
            gq3Var.removeSelfFromStack();
        }
        aq3Var.t(gq3Var, arrayList, null, true, gq3Var.O2, gq3Var.P2, gq3Var.Q2, null);
    }

    @Override
    public final void e() {
        Point point = cn.q;
        if (point.x > point.y) {
            this.a.finishPreviewFragment();
        }
    }

    @Override
    public final boolean mo4f(float f, float f2, int i, View view) {
        boolean z = view instanceof tc9;
        gq3 gq3Var = this.a;
        if (z) {
            tc9 tc9Var = (tc9) view;
            if (tc9Var.r0) {
                gq3Var.q5(tc9Var.getDialogId(), view);
                return true;
            }
        }
        np3 np3Var = gq3Var.G0;
        bea beaVar = np3Var.e0;
        return gq3Var.L4(view, i, f, np3Var.h0);
    }

    @Override
    public final void j(float f) {
        Point point = cn.q;
        if (point.x > point.y) {
            this.a.movePreviewFragment(f);
        }
    }
}
