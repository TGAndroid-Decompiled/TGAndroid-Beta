package defpackage;

import android.graphics.Point;
import android.view.View;
import java.util.ArrayList;
public final class dk3 implements ji5, ye9 {
    public final bm3 a;

    public dk3(bm3 bm3Var) {
        this.a = bm3Var;
    }

    @Override
    public final void a(ki5 ki5Var, long j) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(ll7.a(-j, 0L));
        bm3 bm3Var = this.a;
        vl3 vl3Var = bm3Var.E2;
        if (bm3Var.D2) {
            bm3Var.removeSelfFromStack();
        }
        vl3Var.r(bm3Var, arrayList, null, true, bm3Var.L2, bm3Var.M2, bm3Var.N2, null);
    }

    @Override
    public final boolean mo0c(float f, float f2, int i, View view) {
        boolean z = view instanceof m39;
        bm3 bm3Var = this.a;
        if (z) {
            m39 m39Var = (m39) view;
            if (m39Var.o0) {
                bm3Var.i5(m39Var.getDialogId(), view);
                return true;
            }
        }
        il3 il3Var = bm3Var.D0;
        t3a t3aVar = il3Var.b0;
        return bm3Var.D4(view, i, f, il3Var.e0);
    }

    @Override
    public final void j() {
        Point point = bm.q;
        if (point.x > point.y) {
            this.a.finishPreviewFragment();
        }
    }

    @Override
    public final void o(float f) {
        Point point = bm.q;
        if (point.x > point.y) {
            this.a.movePreviewFragment(f);
        }
    }
}
