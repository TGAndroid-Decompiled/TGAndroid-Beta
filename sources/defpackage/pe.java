package defpackage;

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
public final class pe implements ViewTreeObserver.OnScrollChangedListener {
    public final byte a;
    public final Object b;

    public pe(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onScrollChanged() {
        boolean z;
        w66 w66Var;
        byte b = this.a;
        boolean z2 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ef efVar = ((qe) obj).w;
                if (efVar.f != null && efVar.w.getScrollY() > efVar.x.getTop()) {
                    z = true;
                } else {
                    z = false;
                }
                efVar.j(0, z);
                if (efVar.x0 != null) {
                    if (efVar.w.getHeight() + efVar.w.getScrollY() < efVar.x.getBottom()) {
                        z2 = true;
                    }
                }
                efVar.j(1, z2);
                efVar.w.invalidate();
                return;
            case 1:
                ((on4) obj).run();
                return;
            case 2:
                d76 d76Var = (d76) obj;
                if (d76Var.x0 != null && (w66Var = d76Var.m) != null && w66Var.isShowing()) {
                    int[] iArr = new int[2];
                    d76Var.x0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = d76Var.A0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        d76Var.R();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                dfd dfdVar = (dfd) obj;
                if (dfdVar.l1) {
                    dfdVar.h0();
                    return;
                }
                return;
            default:
                nhd nhdVar = (nhd) obj;
                PopupWindow popupWindow = nhdVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    nhdVar.c();
                    return;
                }
                return;
        }
    }
}
