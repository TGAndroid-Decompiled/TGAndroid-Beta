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
        m06 m06Var;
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
                ((pj4) obj).run();
                return;
            case 2:
                t06 t06Var = (t06) obj;
                if (t06Var.x0 != null && (m06Var = t06Var.m) != null && m06Var.isShowing()) {
                    int[] iArr = new int[2];
                    t06Var.x0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = t06Var.A0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        t06Var.R();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                p3d p3dVar = (p3d) obj;
                if (p3dVar.i1) {
                    p3dVar.h0();
                    return;
                }
                return;
            default:
                y5d y5dVar = (y5d) obj;
                PopupWindow popupWindow = y5dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    y5dVar.c();
                    return;
                }
                return;
        }
    }
}
