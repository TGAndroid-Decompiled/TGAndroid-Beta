package defpackage;

import android.graphics.Point;
import android.view.View;
import java.util.ArrayList;
public final class ei3 implements ud5, c99 {
    public final dk3 a;

    public ei3(dk3 dk3Var) {
        this.a = dk3Var;
    }

    @Override
    public final void a(vd5 vd5Var, long j) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(qg7.a(-j, 0L));
        dk3 dk3Var = this.a;
        xj3 xj3Var = dk3Var.E2;
        if (dk3Var.D2) {
            dk3Var.removeSelfFromStack();
        }
        xj3Var.q(dk3Var, arrayList, null, true, dk3Var.L2, dk3Var.M2, dk3Var.N2, null);
    }

    @Override
    public final boolean mo8d(float f, float f2, int i, View view) {
        boolean z = view instanceof hx8;
        dk3 dk3Var = this.a;
        if (z) {
            hx8 hx8Var = (hx8) view;
            if (hx8Var.p0) {
                dk3Var.h5(hx8Var.getDialogId(), view);
                return true;
            }
        }
        kj3 kj3Var = dk3Var.D0;
        ry9 ry9Var = kj3Var.b0;
        return dk3Var.C4(view, i, f, kj3Var.e0);
    }

    @Override
    public final void f() {
        Point point = gl.q;
        if (point.x > point.y) {
            this.a.finishPreviewFragment();
        }
    }

    @Override
    public final void h(float f) {
        Point point = gl.q;
        if (point.x > point.y) {
            this.a.movePreviewFragment(f);
        }
    }
}
