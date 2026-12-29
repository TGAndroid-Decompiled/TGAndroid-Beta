package defpackage;

import android.graphics.RectF;
import android.location.Location;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class mj5 implements rg9, hk6 {
    public final pj5 a;

    public mj5(pj5 pj5Var) {
        this.a = pj5Var;
    }

    @Override
    public final void c(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        pj5 pj5Var = this.a;
        Location location = pj5Var.W;
        location.setLatitude(messageMedia.geo.lat);
        location.setLongitude(messageMedia.geo._long);
        pj5Var.V = messageMedia.address;
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        RectF rectF;
        boolean z = view instanceof nke;
        pj5 pj5Var = this.a;
        if (z) {
            if (nm.L1(pj5Var)) {
                lk6 lk6Var = new lk6(4);
                lk6Var.p0 = 0L;
                lk6Var.P0 = new mj5(pj5Var);
                pj5Var.presentFragment(lk6Var);
            } else {
                return;
            }
        }
        if ((view instanceof pie) && pj5Var.R != 5) {
            pie pieVar = (pie) view;
            c90 c90Var = new c90(pj5Var.getParentActivity(), null, new be3(pj5Var, (byte) 12), false, 1, pj5Var.getResourceProvider());
            c90Var.F(pj5Var.Y);
            vo voVar = pieVar.c;
            float height = pieVar.getHeight();
            float M = nm.M(12.0f);
            float max = Math.max(height, (M * 2.0f) + voVar.d());
            float height2 = voVar.getHeight() / 2.0f;
            if (fj6.a0) {
                float f3 = -M;
                float f4 = height / 2.0f;
                rectF = new RectF(f3, height2 - f4, max + f3, height2 + f4);
            } else {
                float f5 = height / 2.0f;
                rectF = new RectF((voVar.getWidth() + M) - max, height2 - f5, voVar.getWidth() + M, height2 + f5);
            }
            pj5Var.showSimpleMenu(voVar, rectF, -nm.M(8.0f), nm.M(8.0f), (ActionBarPopupWindow$ActionBarPopupWindowLayout) c90Var.b, true, null);
        }
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
