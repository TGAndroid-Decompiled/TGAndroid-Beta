package defpackage;

import android.location.Location;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class pg5 implements bc9, sg6 {
    public final tg5 a;

    public pg5(tg5 tg5Var) {
        this.a = tg5Var;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        tg5 tg5Var = this.a;
        Location location = tg5Var.V;
        location.setLatitude(messageMedia.geo.lat);
        location.setLongitude(messageMedia.geo._long);
        tg5Var.U = messageMedia.address;
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        boolean z = view instanceof osb;
        tg5 tg5Var = this.a;
        if (z) {
            if (pl.J1(tg5Var)) {
                wg6 wg6Var = new wg6(4);
                wg6Var.m0 = 0L;
                wg6Var.M0 = new pg5(tg5Var);
                tg5Var.presentFragment(wg6Var);
            } else {
                return;
            }
        }
        if ((view instanceof qqb) && tg5Var.Q != 5) {
            m8 m8Var = tg5Var.x;
            if (m8Var == null || !m8Var.isShowing()) {
                y70 y70Var = new y70(tg5Var.getParentActivity(), null, new gj4(tg5Var, (byte) 7), true, 1, null);
                y70Var.u(tg5Var.X);
                m8 m8Var2 = new m8((ActionBarPopupWindow$ActionBarPopupWindowLayout) y70Var.b, -2, -2);
                tg5Var.x = m8Var2;
                m8Var2.e = true;
                m8Var2.c = (short) 220;
                m8Var2.setOutsideTouchable(true);
                tg5Var.x.setClippingEnabled(true);
                tg5Var.x.setAnimationStyle(2131755192);
                tg5Var.x.setFocusable(true);
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) y70Var.b).measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), Integer.MIN_VALUE));
                tg5Var.x.setInputMethodMode(2);
                tg5Var.x.getContentView().setFocusableInTouchMode(true);
                tg5Var.x.showAtLocation(tg5Var.getFragmentView(), 0, (int) (view.getX() + f), (int) ((((ActionBarPopupWindow$ActionBarPopupWindowLayout) y70Var.b).getMeasuredHeight() / 2.0f) + view.getY() + f2));
                tg5Var.x.b();
            }
        }
    }

    @Override
    public final void J(View view, float f, float f2) {
    }
}
