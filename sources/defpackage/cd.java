package defpackage;

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
public final class cd implements ViewTreeObserver.OnScrollChangedListener {
    public final byte a;
    public final Object b;

    public cd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onScrollChanged() {
        boolean z;
        dw5 dw5Var;
        byte b = this.a;
        boolean z2 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                id idVar = ((dd) obj).d;
                if (idVar.f != null && idVar.w.getScrollY() > idVar.x.getTop()) {
                    z = true;
                } else {
                    z = false;
                }
                idVar.i(0, z);
                if (idVar.u0 != null) {
                    if (idVar.w.getHeight() + idVar.w.getScrollY() < idVar.x.getBottom()) {
                        z2 = true;
                    }
                }
                idVar.i(1, z2);
                idVar.w.invalidate();
                return;
            case 1:
                ((uf4) obj).run();
                return;
            case 2:
                jw5 jw5Var = (jw5) obj;
                if (jw5Var.p0 != null && (dw5Var = jw5Var.m) != null && dw5Var.isShowing()) {
                    int[] iArr = new int[2];
                    jw5Var.p0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = jw5Var.s0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        jw5Var.R();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                dxc dxcVar = (dxc) obj;
                if (dxcVar.i1) {
                    dxcVar.h0();
                    return;
                }
                return;
            default:
                mzc mzcVar = (mzc) obj;
                PopupWindow popupWindow = mzcVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    mzcVar.c();
                    return;
                }
                return;
        }
    }
}
