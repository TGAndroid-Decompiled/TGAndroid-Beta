package defpackage;

import android.graphics.Point;
import android.text.TextUtils;
import android.view.View;
public final class hm3 implements h7a, iv4 {
    public final an3 a;

    public hm3(an3 an3Var) {
        this.a = an3Var;
    }

    @Override
    public final void B(yi3 yi3Var) {
        this.a.k5(yi3Var);
    }

    public final void a(lm4 lm4Var) {
        an3 an3Var = this.a;
        if (!an3Var.v3) {
            return;
        }
        im3 im3Var = an3Var.G0;
        if (im3Var != null) {
            im3Var.G0.remove(lm4Var);
            im3 im3Var2 = an3Var.G0;
            String obj = an3Var.n0.getSearchField().getText().toString();
            View currentView = im3Var2.getCurrentView();
            boolean z = true;
            boolean z2 = !im3Var2.k0;
            if (!TextUtils.isEmpty(im3Var2.Q0)) {
                z = z2;
            }
            im3Var2.Q0 = obj;
            im3Var2.P(currentView, im3Var2.getCurrentPosition(), obj, z);
        }
        an3Var.B5(true, null, null, false, true);
        an3Var.c0.a.l(an3Var.b0.r);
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
