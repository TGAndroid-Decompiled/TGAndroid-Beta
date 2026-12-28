package defpackage;

import android.graphics.Point;
import android.text.TextUtils;
import android.view.View;
public final class gm3 implements l5a, hv4 {
    public final zm3 a;

    public gm3(zm3 zm3Var) {
        this.a = zm3Var;
    }

    @Override
    public final void B(xi3 xi3Var) {
        this.a.k5(xi3Var);
    }

    public final void a(km4 km4Var) {
        zm3 zm3Var = this.a;
        if (!zm3Var.v3) {
            return;
        }
        hm3 hm3Var = zm3Var.G0;
        if (hm3Var != null) {
            hm3Var.G0.remove(km4Var);
            hm3 hm3Var2 = zm3Var.G0;
            String obj = zm3Var.n0.getSearchField().getText().toString();
            View currentView = hm3Var2.getCurrentView();
            boolean z = true;
            boolean z2 = !hm3Var2.k0;
            if (!TextUtils.isEmpty(hm3Var2.Q0)) {
                z = z2;
            }
            hm3Var2.Q0 = obj;
            hm3Var2.P(currentView, hm3Var2.getCurrentPosition(), obj, z);
        }
        zm3Var.B5(true, null, null, false, true);
        zm3Var.c0.a.l(zm3Var.b0.r);
    }

    @Override
    public final void e(float f) {
        Point point = nm.q;
        if (point.x > point.y) {
            this.a.movePreviewFragment(f);
        }
    }

    @Override
    public final void finish() {
        Point point = nm.q;
        if (point.x > point.y) {
            this.a.finishPreviewFragment();
        }
    }
}
