package defpackage;

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
public final class bd implements ViewTreeObserver.OnScrollChangedListener {
    public final byte a;
    public final Object b;

    public bd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onScrollChanged() {
        boolean z;
        av5 av5Var;
        byte b = this.a;
        boolean z2 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                hd hdVar = ((cd) obj).d;
                if (hdVar.f != null && hdVar.w.getScrollY() > hdVar.x.getTop()) {
                    z = true;
                } else {
                    z = false;
                }
                hdVar.i(0, z);
                if (hdVar.u0 != null) {
                    if (hdVar.w.getHeight() + hdVar.w.getScrollY() < hdVar.x.getBottom()) {
                        z2 = true;
                    }
                }
                hdVar.i(1, z2);
                hdVar.w.invalidate();
                return;
            case 1:
                ((of4) obj).run();
                return;
            case 2:
                gv5 gv5Var = (gv5) obj;
                if (gv5Var.p0 != null && (av5Var = gv5Var.m) != null && av5Var.isShowing()) {
                    int[] iArr = new int[2];
                    gv5Var.p0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = gv5Var.s0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        gv5Var.R();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                tvc tvcVar = (tvc) obj;
                if (tvcVar.i1) {
                    tvcVar.h0();
                    return;
                }
                return;
            default:
                uxc uxcVar = (uxc) obj;
                PopupWindow popupWindow = uxcVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    uxcVar.c();
                    return;
                }
                return;
        }
    }
}
