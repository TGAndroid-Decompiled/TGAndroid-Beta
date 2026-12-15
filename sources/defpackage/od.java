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
        j06 j06Var;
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
                ((mj4) obj).run();
                return;
            case 2:
                q06 q06Var = (q06) obj;
                if (q06Var.x0 != null && (j06Var = q06Var.m) != null && j06Var.isShowing()) {
                    int[] iArr = new int[2];
                    q06Var.x0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = q06Var.A0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        q06Var.R();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                e3d e3dVar = (e3d) obj;
                if (e3dVar.i1) {
                    e3dVar.h0();
                    return;
                }
                return;
            default:
                m5d m5dVar = (m5d) obj;
                PopupWindow popupWindow = m5dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    m5dVar.c();
                    return;
                }
                return;
        }
    }
}
