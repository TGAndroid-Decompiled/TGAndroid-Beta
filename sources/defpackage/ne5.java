package defpackage;

import android.location.Location;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class ne5 implements j99, pe6 {
    public final re5 a;

    public ne5(re5 re5Var) {
        this.a = re5Var;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        re5 re5Var = this.a;
        Location location = re5Var.V;
        location.setLatitude(messageMedia.geo.lat);
        location.setLongitude(messageMedia.geo._long);
        re5Var.U = messageMedia.address;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        boolean z = view instanceof rpb;
        re5 re5Var = this.a;
        if (z) {
            if (hm.H1(re5Var)) {
                te6 te6Var = new te6(4);
                te6Var.m0 = 0L;
                te6Var.M0 = new ne5(re5Var);
                re5Var.presentFragment(te6Var);
            } else {
                return;
            }
        }
        if ((view instanceof tnb) && re5Var.Q != 5) {
            m8 m8Var = re5Var.x;
            if (m8Var == null || !m8Var.isShowing()) {
                a80 a80Var = new a80(re5Var.getParentActivity(), null, new tk3(re5Var, (byte) 10), true, 1, null);
                a80Var.u(re5Var.X);
                m8 m8Var2 = new m8((ActionBarPopupWindow$ActionBarPopupWindowLayout) a80Var.b, -2, -2);
                re5Var.x = m8Var2;
                m8Var2.e = true;
                m8Var2.c = (short) 220;
                m8Var2.setOutsideTouchable(true);
                re5Var.x.setClippingEnabled(true);
                re5Var.x.setAnimationStyle(2131755192);
                re5Var.x.setFocusable(true);
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) a80Var.b).measure(View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), Integer.MIN_VALUE));
                re5Var.x.setInputMethodMode(2);
                re5Var.x.getContentView().setFocusableInTouchMode(true);
                re5Var.x.showAtLocation(re5Var.getFragmentView(), 0, (int) (view.getX() + f), (int) ((((ActionBarPopupWindow$ActionBarPopupWindowLayout) a80Var.b).getMeasuredHeight() / 2.0f) + view.getY() + f2));
                re5Var.x.b();
            }
        }
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
