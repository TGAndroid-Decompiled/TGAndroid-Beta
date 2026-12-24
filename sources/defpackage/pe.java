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
        z66 z66Var;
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
                ((qn4) obj).run();
                return;
            case 2:
                g76 g76Var = (g76) obj;
                if (g76Var.x0 != null && (z66Var = g76Var.m) != null && z66Var.isShowing()) {
                    int[] iArr = new int[2];
                    g76Var.x0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = g76Var.A0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        g76Var.R();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                mgd mgdVar = (mgd) obj;
                if (mgdVar.l1) {
                    mgdVar.h0();
                    return;
                }
                return;
            default:
                wid widVar = (wid) obj;
                PopupWindow popupWindow = widVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    widVar.c();
                    return;
                }
                return;
        }
    }
}
