package defpackage;

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
public final class pd implements ViewTreeObserver.OnScrollChangedListener {
    public final byte a;
    public final Object b;

    public pd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onScrollChanged() {
        boolean z;
        r56 r56Var;
        byte b = this.a;
        boolean z2 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ee eeVar = ((qd) obj).w;
                if (eeVar.f != null && eeVar.w.getScrollY() > eeVar.x.getTop()) {
                    z = true;
                } else {
                    z = false;
                }
                eeVar.j(0, z);
                if (eeVar.x0 != null) {
                    if (eeVar.w.getHeight() + eeVar.w.getScrollY() < eeVar.x.getBottom()) {
                        z2 = true;
                    }
                }
                eeVar.j(1, z2);
                eeVar.w.invalidate();
                return;
            case 1:
                ((dn4) obj).run();
                return;
            case 2:
                y56 y56Var = (y56) obj;
                if (y56Var.x0 != null && (r56Var = y56Var.m) != null && r56Var.isShowing()) {
                    int[] iArr = new int[2];
                    y56Var.x0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = y56Var.A0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        y56Var.R();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                zdd zddVar = (zdd) obj;
                if (zddVar.l1) {
                    zddVar.h0();
                    return;
                }
                return;
            default:
                igd igdVar = (igd) obj;
                PopupWindow popupWindow = igdVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    igdVar.c();
                    return;
                }
                return;
        }
    }
}
