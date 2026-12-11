package defpackage;

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
public final class nd implements ViewTreeObserver.OnScrollChangedListener {
    public final byte a;
    public final Object b;

    public nd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onScrollChanged() {
        boolean z;
        nz5 nz5Var;
        byte b = this.a;
        boolean z2 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ce ceVar = ((od) obj).w;
                if (ceVar.f != null && ceVar.w.getScrollY() > ceVar.x.getTop()) {
                    z = true;
                } else {
                    z = false;
                }
                ceVar.j(0, z);
                if (ceVar.u0 != null) {
                    if (ceVar.w.getHeight() + ceVar.w.getScrollY() < ceVar.x.getBottom()) {
                        z2 = true;
                    }
                }
                ceVar.j(1, z2);
                ceVar.w.invalidate();
                return;
            case 1:
                ((qi4) obj).run();
                return;
            case 2:
                uz5 uz5Var = (uz5) obj;
                if (uz5Var.x0 != null && (nz5Var = uz5Var.m) != null && nz5Var.isShowing()) {
                    int[] iArr = new int[2];
                    uz5Var.x0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = uz5Var.A0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        uz5Var.R();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                k1d k1dVar = (k1d) obj;
                if (k1dVar.i1) {
                    k1dVar.h0();
                    return;
                }
                return;
            default:
                t3d t3dVar = (t3d) obj;
                PopupWindow popupWindow = t3dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    t3dVar.c();
                    return;
                }
                return;
        }
    }
}
