package defpackage;

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
public final class jd implements ViewTreeObserver.OnScrollChangedListener {
    public final byte a;
    public final Object b;

    public jd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onScrollChanged() {
        boolean z;
        vx5 vx5Var;
        byte b = this.a;
        boolean z2 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                pd pdVar = ((kd) obj).d;
                if (pdVar.f != null && pdVar.w.getScrollY() > pdVar.x.getTop()) {
                    z = true;
                } else {
                    z = false;
                }
                pdVar.i(0, z);
                if (pdVar.u0 != null) {
                    if (pdVar.w.getHeight() + pdVar.w.getScrollY() < pdVar.x.getBottom()) {
                        z2 = true;
                    }
                }
                pdVar.i(1, z2);
                pdVar.w.invalidate();
                return;
            case 1:
                ((oh4) obj).run();
                return;
            case 2:
                by5 by5Var = (by5) obj;
                if (by5Var.p0 != null && (vx5Var = by5Var.m) != null && vx5Var.isShowing()) {
                    int[] iArr = new int[2];
                    by5Var.p0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = by5Var.s0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        by5Var.R();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                dzc dzcVar = (dzc) obj;
                if (dzcVar.i1) {
                    dzcVar.h0();
                    return;
                }
                return;
            default:
                k1d k1dVar = (k1d) obj;
                PopupWindow popupWindow = k1dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    k1dVar.c();
                    return;
                }
                return;
        }
    }
}
