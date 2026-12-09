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
        pz5 pz5Var;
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
                ((ii4) obj).run();
                return;
            case 2:
                wz5 wz5Var = (wz5) obj;
                if (wz5Var.x0 != null && (pz5Var = wz5Var.m) != null && pz5Var.isShowing()) {
                    int[] iArr = new int[2];
                    wz5Var.x0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = wz5Var.A0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        wz5Var.R();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                t1d t1dVar = (t1d) obj;
                if (t1dVar.i1) {
                    t1dVar.h0();
                    return;
                }
                return;
            default:
                d4d d4dVar = (d4d) obj;
                PopupWindow popupWindow = d4dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    d4dVar.c();
                    return;
                }
                return;
        }
    }
}
