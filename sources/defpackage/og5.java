package defpackage;

import android.location.Location;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class og5 implements bc9, rg6 {
    public final sg5 a;

    public og5(sg5 sg5Var) {
        this.a = sg5Var;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        sg5 sg5Var = this.a;
        Location location = sg5Var.V;
        location.setLatitude(messageMedia.geo.lat);
        location.setLongitude(messageMedia.geo._long);
        sg5Var.U = messageMedia.address;
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        boolean z = view instanceof osb;
        sg5 sg5Var = this.a;
        if (z) {
            if (ol.I1(sg5Var)) {
                vg6 vg6Var = new vg6(4);
                vg6Var.m0 = 0L;
                vg6Var.M0 = new og5(sg5Var);
                sg5Var.presentFragment(vg6Var);
            } else {
                return;
            }
        }
        if ((view instanceof qqb) && sg5Var.Q != 5) {
            m8 m8Var = sg5Var.x;
            if (m8Var == null || !m8Var.isShowing()) {
                x70 x70Var = new x70(sg5Var.getParentActivity(), null, new gj4(sg5Var, (byte) 7), true, 1, null);
                x70Var.u(sg5Var.X);
                m8 m8Var2 = new m8((ActionBarPopupWindow$ActionBarPopupWindowLayout) x70Var.b, -2, -2);
                sg5Var.x = m8Var2;
                m8Var2.e = true;
                m8Var2.c = (short) 220;
                m8Var2.setOutsideTouchable(true);
                sg5Var.x.setClippingEnabled(true);
                sg5Var.x.setAnimationStyle(2131755192);
                sg5Var.x.setFocusable(true);
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) x70Var.b).measure(View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), Integer.MIN_VALUE));
                sg5Var.x.setInputMethodMode(2);
                sg5Var.x.getContentView().setFocusableInTouchMode(true);
                sg5Var.x.showAtLocation(sg5Var.getFragmentView(), 0, (int) (view.getX() + f), (int) ((((ActionBarPopupWindow$ActionBarPopupWindowLayout) x70Var.b).getMeasuredHeight() / 2.0f) + view.getY() + f2));
                sg5Var.x.b();
            }
        }
    }

    @Override
    public final void J(View view, float f, float f2) {
    }
}
