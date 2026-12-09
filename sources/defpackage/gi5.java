package defpackage;

import android.location.Location;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class gi5 implements we9, mi6 {
    public final ki5 a;

    public gi5(ki5 ki5Var) {
        this.a = ki5Var;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        ki5 ki5Var = this.a;
        Location location = ki5Var.V;
        location.setLatitude(messageMedia.geo.lat);
        location.setLongitude(messageMedia.geo._long);
        ki5Var.U = messageMedia.address;
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        boolean z = view instanceof evb;
        ki5 ki5Var = this.a;
        if (z) {
            if (bm.K1(ki5Var)) {
                qi6 qi6Var = new qi6(4);
                qi6Var.m0 = 0L;
                qi6Var.M0 = new gi5(ki5Var);
                ki5Var.presentFragment(qi6Var);
            } else {
                return;
            }
        }
        if ((view instanceof gtb) && ki5Var.Q != 5) {
            o8 o8Var = ki5Var.x;
            if (o8Var == null || !o8Var.isShowing()) {
                i80 i80Var = new i80(ki5Var.getParentActivity(), null, new so4(ki5Var, (byte) 7), true, 1, null);
                i80Var.u(ki5Var.X);
                o8 o8Var2 = new o8((ActionBarPopupWindow$ActionBarPopupWindowLayout) i80Var.b, -2, -2);
                ki5Var.x = o8Var2;
                o8Var2.e = true;
                o8Var2.c = (short) 220;
                o8Var2.setOutsideTouchable(true);
                ki5Var.x.setClippingEnabled(true);
                ki5Var.x.setAnimationStyle(2131755192);
                ki5Var.x.setFocusable(true);
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) i80Var.b).measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE));
                ki5Var.x.setInputMethodMode(2);
                ki5Var.x.getContentView().setFocusableInTouchMode(true);
                ki5Var.x.showAtLocation(ki5Var.getFragmentView(), 0, (int) (view.getX() + f), (int) ((((ActionBarPopupWindow$ActionBarPopupWindowLayout) i80Var.b).getMeasuredHeight() / 2.0f) + view.getY() + f2));
                ki5Var.x.b();
            }
        }
    }

    @Override
    public final boolean p0(View view) {
        return false;
    }

    @Override
    public final void Q(View view, float f, float f2) {
    }
}
