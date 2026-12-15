package defpackage;

import android.graphics.RectF;
import android.location.Location;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class fj5 implements vf9, mj6 {
    public final jj5 a;

    public fj5(jj5 jj5Var) {
        this.a = jj5Var;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        jj5 jj5Var = this.a;
        Location location = jj5Var.T;
        location.setLatitude(messageMedia.geo.lat);
        location.setLongitude(messageMedia.geo._long);
        jj5Var.S = messageMedia.address;
    }

    @Override
    public final void g(float f, float f2, int i, View view) {
        RectF rectF;
        boolean z = view instanceof ywb;
        jj5 jj5Var = this.a;
        if (z) {
            if (bm.K1(jj5Var)) {
                qj6 qj6Var = new qj6(4);
                qj6Var.m0 = 0L;
                qj6Var.M0 = new fj5(jj5Var);
                jj5Var.presentFragment(qj6Var);
            } else {
                return;
            }
        }
        if ((view instanceof avb) && jj5Var.O != 5) {
            avb avbVar = (avb) view;
            j80 j80Var = new j80(jj5Var.getParentActivity(), null, new yl4(jj5Var, (byte) 8), false, 1, jj5Var.getResourceProvider());
            j80Var.u(jj5Var.V);
            jo joVar = avbVar.c;
            float height = avbVar.getHeight();
            float M = bm.M(12.0f);
            float max = Math.max(height, (M * 2.0f) + joVar.d());
            float height2 = joVar.getHeight() / 2.0f;
            if (ki6.a0) {
                float f3 = -M;
                float f4 = height / 2.0f;
                rectF = new RectF(f3, height2 - f4, max + f3, height2 + f4);
            } else {
                float f5 = height / 2.0f;
                rectF = new RectF((joVar.getWidth() + M) - max, height2 - f5, joVar.getWidth() + M, height2 + f5);
            }
            jj5Var.showSimpleMenu(joVar, rectF, -bm.M(8.0f), bm.M(8.0f), (ActionBarPopupWindow$ActionBarPopupWindowLayout) j80Var.b, true, null);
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
