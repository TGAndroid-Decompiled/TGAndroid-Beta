package defpackage;

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
public final class kd implements ViewTreeObserver.OnScrollChangedListener {
    public final byte a;
    public final Object b;

    public kd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onScrollChanged() {
        boolean z;
        xx5 xx5Var;
        byte b = this.a;
        boolean z2 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                qd qdVar = ((ld) obj).d;
                if (qdVar.f != null && qdVar.w.getScrollY() > qdVar.x.getTop()) {
                    z = true;
                } else {
                    z = false;
                }
                qdVar.i(0, z);
                if (qdVar.u0 != null) {
                    if (qdVar.w.getHeight() + qdVar.w.getScrollY() < qdVar.x.getBottom()) {
                        z2 = true;
                    }
                }
                qdVar.i(1, z2);
                qdVar.w.invalidate();
                return;
            case 1:
                ((ph4) obj).run();
                return;
            case 2:
                dy5 dy5Var = (dy5) obj;
                if (dy5Var.p0 != null && (xx5Var = dy5Var.m) != null && xx5Var.isShowing()) {
                    int[] iArr = new int[2];
                    dy5Var.p0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = dy5Var.s0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        dy5Var.R();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ezc ezcVar = (ezc) obj;
                if (ezcVar.i1) {
                    ezcVar.h0();
                    return;
                }
                return;
            default:
                l1d l1dVar = (l1d) obj;
                PopupWindow popupWindow = l1dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    l1dVar.c();
                    return;
                }
                return;
        }
    }
}
