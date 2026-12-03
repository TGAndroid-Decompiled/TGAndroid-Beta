package defpackage;

import android.location.Location;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class ng5 implements ac9, qg6 {
    public final rg5 a;

    public ng5(rg5 rg5Var) {
        this.a = rg5Var;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        rg5 rg5Var = this.a;
        Location location = rg5Var.V;
        location.setLatitude(messageMedia.geo.lat);
        location.setLongitude(messageMedia.geo._long);
        rg5Var.U = messageMedia.address;
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        boolean z = view instanceof nsb;
        rg5 rg5Var = this.a;
        if (z) {
            if (ol.I1(rg5Var)) {
                ug6 ug6Var = new ug6(4);
                ug6Var.m0 = 0L;
                ug6Var.M0 = new ng5(rg5Var);
                rg5Var.presentFragment(ug6Var);
            } else {
                return;
            }
        }
        if ((view instanceof pqb) && rg5Var.Q != 5) {
            m8 m8Var = rg5Var.x;
            if (m8Var == null || !m8Var.isShowing()) {
                x70 x70Var = new x70(rg5Var.getParentActivity(), null, new fj4(rg5Var, (byte) 7), true, 1, null);
                x70Var.u(rg5Var.X);
                m8 m8Var2 = new m8((ActionBarPopupWindow$ActionBarPopupWindowLayout) x70Var.b, -2, -2);
                rg5Var.x = m8Var2;
                m8Var2.e = true;
                m8Var2.c = (short) 220;
                m8Var2.setOutsideTouchable(true);
                rg5Var.x.setClippingEnabled(true);
                rg5Var.x.setAnimationStyle(2131755192);
                rg5Var.x.setFocusable(true);
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) x70Var.b).measure(View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), Integer.MIN_VALUE));
                rg5Var.x.setInputMethodMode(2);
                rg5Var.x.getContentView().setFocusableInTouchMode(true);
                rg5Var.x.showAtLocation(rg5Var.getFragmentView(), 0, (int) (view.getX() + f), (int) ((((ActionBarPopupWindow$ActionBarPopupWindowLayout) x70Var.b).getMeasuredHeight() / 2.0f) + view.getY() + f2));
                rg5Var.x.b();
            }
        }
    }

    @Override
    public final void J(View view, float f, float f2) {
    }
}
