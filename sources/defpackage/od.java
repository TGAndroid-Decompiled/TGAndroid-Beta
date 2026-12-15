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
        l06 l06Var;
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
                ((oj4) obj).run();
                return;
            case 2:
                s06 s06Var = (s06) obj;
                if (s06Var.x0 != null && (l06Var = s06Var.m) != null && l06Var.isShowing()) {
                    int[] iArr = new int[2];
                    s06Var.x0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = s06Var.A0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        s06Var.R();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                n3d n3dVar = (n3d) obj;
                if (n3dVar.i1) {
                    n3dVar.h0();
                    return;
                }
                return;
            default:
                w5d w5dVar = (w5d) obj;
                PopupWindow popupWindow = w5dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    w5dVar.c();
                    return;
                }
                return;
        }
    }
}
