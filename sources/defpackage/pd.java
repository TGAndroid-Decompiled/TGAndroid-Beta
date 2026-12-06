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
        ly5 ly5Var;
        byte b = this.a;
        boolean z2 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                wd wdVar = ((qd) obj).f;
                if (wdVar.f != null && wdVar.w.getScrollY() > wdVar.x.getTop()) {
                    z = true;
                } else {
                    z = false;
                }
                wdVar.l(0, z);
                if (wdVar.u0 != null) {
                    if (wdVar.w.getHeight() + wdVar.w.getScrollY() < wdVar.x.getBottom()) {
                        z2 = true;
                    }
                }
                wdVar.l(1, z2);
                wdVar.w.invalidate();
                return;
            case 1:
                ((ei4) obj).run();
                return;
            case 2:
                sy5 sy5Var = (sy5) obj;
                if (sy5Var.x0 != null && (ly5Var = sy5Var.m) != null && ly5Var.isShowing()) {
                    int[] iArr = new int[2];
                    sy5Var.x0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = sy5Var.A0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        sy5Var.R();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                a1d a1dVar = (a1d) obj;
                if (a1dVar.i1) {
                    a1dVar.h0();
                    return;
                }
                return;
            default:
                i3d i3dVar = (i3d) obj;
                PopupWindow popupWindow = i3dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    i3dVar.c();
                    return;
                }
                return;
        }
    }
}
