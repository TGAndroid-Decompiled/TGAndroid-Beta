package defpackage;

import android.location.Location;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class rd5 implements a99, ud6 {
    public final vd5 a;

    public rd5(vd5 vd5Var) {
        this.a = vd5Var;
    }

    @Override
    public final boolean C(View view) {
        return false;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        vd5 vd5Var = this.a;
        Location location = vd5Var.V;
        location.setLatitude(messageMedia.geo.lat);
        location.setLongitude(messageMedia.geo._long);
        vd5Var.U = messageMedia.address;
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
        boolean z = view instanceof gpb;
        vd5 vd5Var = this.a;
        if (z) {
            if (gl.I1(vd5Var)) {
                yd6 yd6Var = new yd6(4);
                yd6Var.m0 = 0L;
                yd6Var.M0 = new rd5(vd5Var);
                vd5Var.presentFragment(yd6Var);
            } else {
                return;
            }
        }
        if ((view instanceof hnb) && vd5Var.Q != 5) {
            m8 m8Var = vd5Var.x;
            if (m8Var == null || !m8Var.isShowing()) {
                a70 a70Var = new a70(vd5Var.getParentActivity(), null, new ui4(vd5Var, (byte) 6), true, 1, null);
                a70Var.u(vd5Var.X);
                m8 m8Var2 = new m8((ActionBarPopupWindow$ActionBarPopupWindowLayout) a70Var.b, -2, -2);
                vd5Var.x = m8Var2;
                m8Var2.e = true;
                m8Var2.c = (short) 220;
                m8Var2.setOutsideTouchable(true);
                vd5Var.x.setClippingEnabled(true);
                vd5Var.x.setAnimationStyle(2131755192);
                vd5Var.x.setFocusable(true);
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) a70Var.b).measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), Integer.MIN_VALUE));
                vd5Var.x.setInputMethodMode(2);
                vd5Var.x.getContentView().setFocusableInTouchMode(true);
                vd5Var.x.showAtLocation(vd5Var.getFragmentView(), 0, (int) (view.getX() + f), (int) ((((ActionBarPopupWindow$ActionBarPopupWindowLayout) a70Var.b).getMeasuredHeight() / 2.0f) + view.getY() + f2));
                vd5Var.x.b();
            }
        }
    }

    @Override
    public final void u(View view, float f, float f2) {
    }
}
