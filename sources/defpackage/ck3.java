package defpackage;

import android.graphics.Point;
import android.view.View;
import java.util.ArrayList;
public final class ck3 implements ii5, pe9 {
    public final am3 a;

    public ck3(am3 am3Var) {
        this.a = am3Var;
    }

    @Override
    public final void a(ji5 ji5Var, long j) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(yk7.a(-j, 0L));
        am3 am3Var = this.a;
        ul3 ul3Var = am3Var.E2;
        if (am3Var.D2) {
            am3Var.removeSelfFromStack();
        }
        ul3Var.t(am3Var, arrayList, null, true, am3Var.L2, am3Var.M2, am3Var.N2, null);
    }

    @Override
    public final boolean mo14c(float f, float f2, int i, View view) {
        boolean z = view instanceof b39;
        am3 am3Var = this.a;
        if (z) {
            b39 b39Var = (b39) view;
            if (b39Var.o0) {
                am3Var.j5(b39Var.getDialogId(), view);
                return true;
            }
        }
        hl3 hl3Var = am3Var.D0;
        k3a k3aVar = hl3Var.b0;
        return am3Var.E4(view, i, f, hl3Var.e0);
    }

    @Override
    public final void g() {
        Point point = am.q;
        if (point.x > point.y) {
            this.a.finishPreviewFragment();
        }
    }

    @Override
    public final void n(float f) {
        Point point = am.q;
        if (point.x > point.y) {
            this.a.movePreviewFragment(f);
        }
    }
}
