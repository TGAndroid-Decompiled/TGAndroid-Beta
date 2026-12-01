package defpackage;

import android.graphics.Point;
import android.view.View;
import java.util.ArrayList;
public final class aj3 implements xf5, kb9 {
    public final yk3 a;

    public aj3(yk3 yk3Var) {
        this.a = yk3Var;
    }

    @Override
    public final void a(yf5 yf5Var, long j) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(ui7.a(-j, 0L));
        yk3 yk3Var = this.a;
        sk3 sk3Var = yk3Var.E2;
        if (yk3Var.D2) {
            yk3Var.removeSelfFromStack();
        }
        sk3Var.q(yk3Var, arrayList, null, true, yk3Var.L2, yk3Var.M2, yk3Var.N2, null);
    }

    @Override
    public final void g() {
        Point point = gl.q;
        if (point.x > point.y) {
            this.a.finishPreviewFragment();
        }
    }

    @Override
    public final boolean mo23h(float f, float f2, int i, View view) {
        boolean z = view instanceof tz8;
        yk3 yk3Var = this.a;
        if (z) {
            tz8 tz8Var = (tz8) view;
            if (tz8Var.p0) {
                yk3Var.h5(tz8Var.getDialogId(), view);
                return true;
            }
        }
        fk3 fk3Var = yk3Var.D0;
        b1a b1aVar = fk3Var.b0;
        return yk3Var.C4(view, i, f, fk3Var.e0);
    }

    @Override
    public final void l(float f) {
        Point point = gl.q;
        if (point.x > point.y) {
            this.a.movePreviewFragment(f);
        }
    }
}
