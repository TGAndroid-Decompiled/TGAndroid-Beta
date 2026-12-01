package defpackage;

import android.location.Location;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class tf5 implements jb9, wf6 {
    public final xf5 a;

    public tf5(xf5 xf5Var) {
        this.a = xf5Var;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        xf5 xf5Var = this.a;
        Location location = xf5Var.V;
        location.setLatitude(messageMedia.geo.lat);
        location.setLongitude(messageMedia.geo._long);
        xf5Var.U = messageMedia.address;
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        boolean z = view instanceof vrb;
        xf5 xf5Var = this.a;
        if (z) {
            if (gl.I1(xf5Var)) {
                ag6 ag6Var = new ag6(4);
                ag6Var.m0 = 0L;
                ag6Var.M0 = new tf5(xf5Var);
                xf5Var.presentFragment(ag6Var);
            } else {
                return;
            }
        }
        if ((view instanceof xpb) && xf5Var.Q != 5) {
            m8 m8Var = xf5Var.x;
            if (m8Var == null || !m8Var.isShowing()) {
                k70 k70Var = new k70(xf5Var.getParentActivity(), null, new li4(xf5Var, (byte) 7), true, 1, null);
                k70Var.u(xf5Var.X);
                m8 m8Var2 = new m8((ActionBarPopupWindow$ActionBarPopupWindowLayout) k70Var.b, -2, -2);
                xf5Var.x = m8Var2;
                m8Var2.e = true;
                m8Var2.c = (short) 220;
                m8Var2.setOutsideTouchable(true);
                xf5Var.x.setClippingEnabled(true);
                xf5Var.x.setAnimationStyle(2131755192);
                xf5Var.x.setFocusable(true);
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) k70Var.b).measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), Integer.MIN_VALUE));
                xf5Var.x.setInputMethodMode(2);
                xf5Var.x.getContentView().setFocusableInTouchMode(true);
                xf5Var.x.showAtLocation(xf5Var.getFragmentView(), 0, (int) (view.getX() + f), (int) ((((ActionBarPopupWindow$ActionBarPopupWindowLayout) k70Var.b).getMeasuredHeight() / 2.0f) + view.getY() + f2));
                xf5Var.x.b();
            }
        }
    }

    @Override
    public final void H(View view, float f, float f2) {
    }
}
