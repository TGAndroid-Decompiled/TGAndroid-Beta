package defpackage;

import android.graphics.RectF;
import android.location.Location;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class bp5 implements jn9, xp6 {
    public final fp5 a;

    public bp5(fp5 fp5Var) {
        this.a = fp5Var;
    }

    @Override
    public final boolean G(View view) {
        return false;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        fp5 fp5Var = this.a;
        Location location = fp5Var.W;
        location.setLatitude(messageMedia.geo.lat);
        location.setLongitude(messageMedia.geo._long);
        fp5Var.V = messageMedia.address;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        RectF rectF;
        boolean z = view instanceof u5c;
        fp5 fp5Var = this.a;
        if (z) {
            if (cn.L1(fp5Var)) {
                bq6 bq6Var = new bq6(4);
                bq6Var.p0 = 0L;
                bq6Var.P0 = new bp5(fp5Var);
                fp5Var.presentFragment(bq6Var);
            } else {
                return;
            }
        }
        if ((view instanceof w3c) && fp5Var.R != 5) {
            w3c w3cVar = (w3c) view;
            u90 u90Var = new u90(fp5Var.getParentActivity(), null, new mo4(fp5Var, (byte) 8), false, 1, fp5Var.getResourceProvider());
            u90Var.u(fp5Var.Y);
            kp kpVar = w3cVar.c;
            float height = w3cVar.getHeight();
            float M = cn.M(12.0f);
            float max = Math.max(height, (M * 2.0f) + kpVar.d());
            float height2 = kpVar.getHeight() / 2.0f;
            if (uo6.a0) {
                float f3 = -M;
                float f4 = height / 2.0f;
                rectF = new RectF(f3, height2 - f4, max + f3, height2 + f4);
            } else {
                float f5 = height / 2.0f;
                rectF = new RectF((kpVar.getWidth() + M) - max, height2 - f5, kpVar.getWidth() + M, height2 + f5);
            }
            fp5Var.showSimpleMenu(kpVar, rectF, -cn.M(8.0f), cn.M(8.0f), (ActionBarPopupWindow$ActionBarPopupWindowLayout) u90Var.b, true, null);
        }
    }

    @Override
    public final void x(View view, float f, float f2) {
    }
}
