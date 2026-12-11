package defpackage;

import android.graphics.RectF;
import android.location.Location;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class fi5 implements ne9, li6 {
    public final ji5 a;

    public fi5(ji5 ji5Var) {
        this.a = ji5Var;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        ji5 ji5Var = this.a;
        Location location = ji5Var.T;
        location.setLatitude(messageMedia.geo.lat);
        location.setLongitude(messageMedia.geo._long);
        ji5Var.S = messageMedia.address;
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        RectF rectF;
        boolean z = view instanceof avb;
        ji5 ji5Var = this.a;
        if (z) {
            if (am.K1(ji5Var)) {
                pi6 pi6Var = new pi6(4);
                pi6Var.m0 = 0L;
                pi6Var.M0 = new fi5(ji5Var);
                ji5Var.presentFragment(pi6Var);
            } else {
                return;
            }
        }
        if ((view instanceof btb) && ji5Var.O != 5) {
            btb btbVar = (btb) view;
            i80 i80Var = new i80(ji5Var.getParentActivity(), null, new fj4(ji5Var, (byte) 9), false, 1, ji5Var.getResourceProvider());
            i80Var.u(ji5Var.V);
            io ioVar = btbVar.c;
            float height = btbVar.getHeight();
            float M = am.M(12.0f);
            float max = Math.max(height, (M * 2.0f) + ioVar.d());
            float height2 = ioVar.getHeight() / 2.0f;
            if (jh6.a0) {
                float f3 = -M;
                float f4 = height / 2.0f;
                rectF = new RectF(f3, height2 - f4, max + f3, height2 + f4);
            } else {
                float f5 = height / 2.0f;
                rectF = new RectF((ioVar.getWidth() + M) - max, height2 - f5, ioVar.getWidth() + M, height2 + f5);
            }
            ji5Var.showSimpleMenu(ioVar, rectF, -am.M(8.0f), am.M(8.0f), (ActionBarPopupWindow$ActionBarPopupWindowLayout) i80Var.b, true, null);
        }
    }

    @Override
    public final boolean o0(View view) {
        return false;
    }

    @Override
    public final void O(View view, float f, float f2) {
    }
}
