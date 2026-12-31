package defpackage;

import android.graphics.RectF;
import android.location.Location;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class ng5 implements gb9, rg6 {
    public final qg5 a;

    public ng5(qg5 qg5Var) {
        this.a = qg5Var;
    }

    @Override
    public final void c(mfc mfcVar, int i, boolean z, int i2, long j) {
        qg5 qg5Var = this.a;
        Location location = qg5Var.W;
        location.setLatitude(mfcVar.geo.lat);
        location.setLongitude(mfcVar.geo._long);
        qg5Var.V = mfcVar.address;
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        RectF rectF;
        boolean z = view instanceof pte;
        qg5 qg5Var = this.a;
        if (z) {
            if (pm.L1(qg5Var)) {
                vg6 vg6Var = new vg6(4);
                vg6Var.p0 = 0L;
                vg6Var.P0 = new ng5(qg5Var);
                qg5Var.presentFragment(vg6Var);
            } else {
                return;
            }
        }
        if ((view instanceof rre) && qg5Var.R != 5) {
            rre rreVar = (rre) view;
            x80 x80Var = new x80(qg5Var.getParentActivity(), null, new ej4(qg5Var, (byte) 7), false, 1, qg5Var.getResourceProvider());
            x80Var.L(qg5Var.Y);
            xo xoVar = rreVar.c;
            float height = rreVar.getHeight();
            float M = pm.M(12.0f);
            float max = Math.max(height, (M * 2.0f) + xoVar.d());
            float height2 = xoVar.getHeight() / 2.0f;
            if (rf6.a0) {
                float f3 = -M;
                float f4 = height / 2.0f;
                rectF = new RectF(f3, height2 - f4, max + f3, height2 + f4);
            } else {
                float f5 = height / 2.0f;
                rectF = new RectF((xoVar.getWidth() + M) - max, height2 - f5, xoVar.getWidth() + M, height2 + f5);
            }
            qg5Var.showSimpleMenu(xoVar, rectF, -pm.M(8.0f), pm.M(8.0f), (ActionBarPopupWindow$ActionBarPopupWindowLayout) x80Var.b, true, null);
        }
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void o(View view, float f, float f2) {
    }
}
