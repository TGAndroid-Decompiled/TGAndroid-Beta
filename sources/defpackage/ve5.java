package defpackage;

import android.location.Location;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class ve5 implements ga9, ze6 {
    public final ze5 a;

    public ve5(ze5 ze5Var) {
        this.a = ze5Var;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        ze5 ze5Var = this.a;
        Location location = ze5Var.V;
        location.setLatitude(messageMedia.geo.lat);
        location.setLongitude(messageMedia.geo._long);
        ze5Var.U = messageMedia.address;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        boolean z = view instanceof oqb;
        ze5 ze5Var = this.a;
        if (z) {
            if (hl.I1(ze5Var)) {
                df6 df6Var = new df6(4);
                df6Var.m0 = 0L;
                df6Var.M0 = new ve5(ze5Var);
                ze5Var.presentFragment(df6Var);
            } else {
                return;
            }
        }
        if ((view instanceof pob) && ze5Var.Q != 5) {
            m8 m8Var = ze5Var.x;
            if (m8Var == null || !m8Var.isShowing()) {
                a70 a70Var = new a70(ze5Var.getParentActivity(), null, new yj3(ze5Var, (byte) 10), true, 1, null);
                a70Var.u(ze5Var.X);
                m8 m8Var2 = new m8((ActionBarPopupWindow$ActionBarPopupWindowLayout) a70Var.b, -2, -2);
                ze5Var.x = m8Var2;
                m8Var2.e = true;
                m8Var2.c = (short) 220;
                m8Var2.setOutsideTouchable(true);
                ze5Var.x.setClippingEnabled(true);
                ze5Var.x.setAnimationStyle(2131755192);
                ze5Var.x.setFocusable(true);
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) a70Var.b).measure(View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), Integer.MIN_VALUE));
                ze5Var.x.setInputMethodMode(2);
                ze5Var.x.getContentView().setFocusableInTouchMode(true);
                ze5Var.x.showAtLocation(ze5Var.getFragmentView(), 0, (int) (view.getX() + f), (int) ((((ActionBarPopupWindow$ActionBarPopupWindowLayout) a70Var.b).getMeasuredHeight() / 2.0f) + view.getY() + f2));
                ze5Var.x.b();
            }
        }
    }

    @Override
    public final boolean r(View view) {
        return false;
    }

    @Override
    public final void m(View view, float f, float f2) {
    }
}
