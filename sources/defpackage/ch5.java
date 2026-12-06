package defpackage;

import android.location.Location;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class ch5 implements rd9, hh6 {
    public final gh5 a;

    public ch5(gh5 gh5Var) {
        this.a = gh5Var;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        gh5 gh5Var = this.a;
        Location location = gh5Var.V;
        location.setLatitude(messageMedia.geo.lat);
        location.setLongitude(messageMedia.geo._long);
        gh5Var.U = messageMedia.address;
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        boolean z = view instanceof iub;
        gh5 gh5Var = this.a;
        if (z) {
            if (ul.J1(gh5Var)) {
                lh6 lh6Var = new lh6(4);
                lh6Var.m0 = 0L;
                lh6Var.M0 = new ch5(gh5Var);
                gh5Var.presentFragment(lh6Var);
            } else {
                return;
            }
        }
        if ((view instanceof ksb) && gh5Var.Q != 5) {
            o8 o8Var = gh5Var.x;
            if (o8Var == null || !o8Var.isShowing()) {
                d80 d80Var = new d80(gh5Var.getParentActivity(), null, new xu4(gh5Var, (byte) 4), true, 1, null);
                d80Var.u(gh5Var.X);
                o8 o8Var2 = new o8((ActionBarPopupWindow$ActionBarPopupWindowLayout) d80Var.b, -2, -2);
                gh5Var.x = o8Var2;
                o8Var2.e = true;
                o8Var2.c = (short) 220;
                o8Var2.setOutsideTouchable(true);
                gh5Var.x.setClippingEnabled(true);
                gh5Var.x.setAnimationStyle(2131755192);
                gh5Var.x.setFocusable(true);
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) d80Var.b).measure(View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), Integer.MIN_VALUE));
                gh5Var.x.setInputMethodMode(2);
                gh5Var.x.getContentView().setFocusableInTouchMode(true);
                gh5Var.x.showAtLocation(gh5Var.getFragmentView(), 0, (int) (view.getX() + f), (int) ((((ActionBarPopupWindow$ActionBarPopupWindowLayout) d80Var.b).getMeasuredHeight() / 2.0f) + view.getY() + f2));
                gh5Var.x.b();
            }
        }
    }

    @Override
    public final boolean o0(View view) {
        return false;
    }

    @Override
    public final void Q(View view, float f, float f2) {
    }
}
