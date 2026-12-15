package defpackage;

import android.graphics.RectF;
import android.location.Location;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class aj5 implements pf9, hj6 {
    public final ej5 a;

    public aj5(ej5 ej5Var) {
        this.a = ej5Var;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        ej5 ej5Var = this.a;
        Location location = ej5Var.T;
        location.setLatitude(messageMedia.geo.lat);
        location.setLongitude(messageMedia.geo._long);
        ej5Var.S = messageMedia.address;
    }

    @Override
    public final void g(float f, float f2, int i, View view) {
        RectF rectF;
        boolean z = view instanceof nwb;
        ej5 ej5Var = this.a;
        if (z) {
            if (bm.K1(ej5Var)) {
                lj6 lj6Var = new lj6(4);
                lj6Var.m0 = 0L;
                lj6Var.M0 = new aj5(ej5Var);
                ej5Var.presentFragment(lj6Var);
            } else {
                return;
            }
        }
        if ((view instanceof pub) && ej5Var.O != 5) {
            pub pubVar = (pub) view;
            j80 j80Var = new j80(ej5Var.getParentActivity(), null, new vl4(ej5Var, (byte) 8), false, 1, ej5Var.getResourceProvider());
            j80Var.u(ej5Var.V);
            jo joVar = pubVar.c;
            float height = pubVar.getHeight();
            float M = bm.M(12.0f);
            float max = Math.max(height, (M * 2.0f) + joVar.d());
            float height2 = joVar.getHeight() / 2.0f;
            if (fi6.a0) {
                float f3 = -M;
                float f4 = height / 2.0f;
                rectF = new RectF(f3, height2 - f4, max + f3, height2 + f4);
            } else {
                float f5 = height / 2.0f;
                rectF = new RectF((joVar.getWidth() + M) - max, height2 - f5, joVar.getWidth() + M, height2 + f5);
            }
            ej5Var.showSimpleMenu(joVar, rectF, -bm.M(8.0f), bm.M(8.0f), (ActionBarPopupWindow$ActionBarPopupWindowLayout) j80Var.b, true, null);
        }
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    @Override
    public final void l(View view, float f, float f2) {
    }
}
