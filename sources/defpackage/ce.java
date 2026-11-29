package defpackage;

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
public final class ce implements ViewTreeObserver.OnScrollChangedListener {
    public final byte a;
    public final Object b;

    public ce(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onScrollChanged() {
        boolean z;
        vv5 vv5Var;
        byte b = this.a;
        boolean z2 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ie ieVar = ((de) obj).d;
                if (ieVar.f != null && ieVar.w.getScrollY() > ieVar.x.getTop()) {
                    z = true;
                } else {
                    z = false;
                }
                ieVar.i(0, z);
                if (ieVar.u0 != null) {
                    if (ieVar.w.getHeight() + ieVar.w.getScrollY() < ieVar.x.getBottom()) {
                        z2 = true;
                    }
                }
                ieVar.i(1, z2);
                ieVar.w.invalidate();
                return;
            case 1:
                ((wf4) obj).run();
                return;
            case 2:
                bw5 bw5Var = (bw5) obj;
                if (bw5Var.k0 != null && (vv5Var = bw5Var.m) != null && vv5Var.isShowing()) {
                    int[] iArr = new int[2];
                    bw5Var.k0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = bw5Var.n0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        bw5Var.P();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                cwc cwcVar = (cwc) obj;
                if (cwcVar.i1) {
                    cwcVar.h0();
                    return;
                }
                return;
            default:
                eyc eycVar = (eyc) obj;
                PopupWindow popupWindow = eycVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    eycVar.c();
                    return;
                }
                return;
        }
    }
}
