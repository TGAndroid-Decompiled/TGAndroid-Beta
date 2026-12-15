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
        o06 o06Var;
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
                v06 v06Var = (v06) obj;
                if (v06Var.x0 != null && (o06Var = v06Var.m) != null && o06Var.isShowing()) {
                    int[] iArr = new int[2];
                    v06Var.x0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = v06Var.A0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        v06Var.R();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                r3d r3dVar = (r3d) obj;
                if (r3dVar.i1) {
                    r3dVar.h0();
                    return;
                }
                return;
            default:
                a6d a6dVar = (a6d) obj;
                PopupWindow popupWindow = a6dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    a6dVar.c();
                    return;
                }
                return;
        }
    }
}
