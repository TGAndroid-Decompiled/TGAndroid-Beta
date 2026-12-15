package defpackage;

import android.graphics.RectF;
import android.location.Location;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class dj5 implements tf9, kj6 {
    public final hj5 a;

    public dj5(hj5 hj5Var) {
        this.a = hj5Var;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        hj5 hj5Var = this.a;
        Location location = hj5Var.T;
        location.setLatitude(messageMedia.geo.lat);
        location.setLongitude(messageMedia.geo._long);
        hj5Var.S = messageMedia.address;
    }

    @Override
    public final void g(float f, float f2, int i, View view) {
        RectF rectF;
        boolean z = view instanceof wwb;
        hj5 hj5Var = this.a;
        if (z) {
            if (bm.K1(hj5Var)) {
                oj6 oj6Var = new oj6(4);
                oj6Var.m0 = 0L;
                oj6Var.M0 = new dj5(hj5Var);
                hj5Var.presentFragment(oj6Var);
            } else {
                return;
            }
        }
        if ((view instanceof yub) && hj5Var.O != 5) {
            yub yubVar = (yub) view;
            j80 j80Var = new j80(hj5Var.getParentActivity(), null, new yl4(hj5Var, (byte) 8), false, 1, hj5Var.getResourceProvider());
            j80Var.u(hj5Var.V);
            jo joVar = yubVar.c;
            float height = yubVar.getHeight();
            float M = bm.M(12.0f);
            float max = Math.max(height, (M * 2.0f) + joVar.d());
            float height2 = joVar.getHeight() / 2.0f;
            if (ii6.a0) {
                float f3 = -M;
                float f4 = height / 2.0f;
                rectF = new RectF(f3, height2 - f4, max + f3, height2 + f4);
            } else {
                float f5 = height / 2.0f;
                rectF = new RectF((joVar.getWidth() + M) - max, height2 - f5, joVar.getWidth() + M, height2 + f5);
            }
            hj5Var.showSimpleMenu(joVar, rectF, -bm.M(8.0f), bm.M(8.0f), (ActionBarPopupWindow$ActionBarPopupWindowLayout) j80Var.b, true, null);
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
