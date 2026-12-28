package defpackage;

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
public final class le implements ViewTreeObserver.OnScrollChangedListener {
    public final byte a;
    public final Object b;

    public le(Object obj, byte b) {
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
                ze zeVar = ((me) obj).w;
                if (zeVar.f != null && zeVar.w.getScrollY() > zeVar.x.getTop()) {
                    z = true;
                } else {
                    z = false;
                }
                zeVar.j(0, z);
                if (zeVar.x0 != null) {
                    if (zeVar.w.getHeight() + zeVar.w.getScrollY() < zeVar.x.getBottom()) {
                        z2 = true;
                    }
                }
                zeVar.j(1, z2);
                zeVar.w.invalidate();
                return;
            case 1:
                ((rj4) obj).run();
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
                hqf hqfVar = (hqf) obj;
                if (hqfVar.l1) {
                    hqfVar.h0();
                    return;
                }
                return;
            default:
                psf psfVar = (psf) obj;
                PopupWindow popupWindow = psfVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    psfVar.c();
                    return;
                }
                return;
        }
    }
}
