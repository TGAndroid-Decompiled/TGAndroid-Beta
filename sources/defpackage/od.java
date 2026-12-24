package defpackage;

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
public final class od implements ViewTreeObserver.OnScrollChangedListener {
    public final byte a;
    public final Object b;

    public od(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onScrollChanged() {
        boolean z;
        z06 z06Var;
        byte b = this.a;
        boolean z2 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                de deVar = ((pd) obj).w;
                if (deVar.f != null && deVar.w.getScrollY() > deVar.x.getTop()) {
                    z = true;
                } else {
                    z = false;
                }
                deVar.j(0, z);
                if (deVar.u0 != null) {
                    if (deVar.w.getHeight() + deVar.w.getScrollY() < deVar.x.getBottom()) {
                        z2 = true;
                    }
                }
                deVar.j(1, z2);
                deVar.w.invalidate();
                return;
            case 1:
                ((ui4) obj).run();
                return;
            case 2:
                g16 g16Var = (g16) obj;
                if (g16Var.x0 != null && (z06Var = g16Var.m) != null && z06Var.isShowing()) {
                    int[] iArr = new int[2];
                    g16Var.x0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = g16Var.A0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        g16Var.R();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                x6d x6dVar = (x6d) obj;
                if (x6dVar.i1) {
                    x6dVar.h0();
                    return;
                }
                return;
            default:
                h9d h9dVar = (h9d) obj;
                PopupWindow popupWindow = h9dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    h9dVar.c();
                    return;
                }
                return;
        }
    }
}
