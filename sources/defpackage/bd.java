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
        bx5 bx5Var;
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
                ((tg4) obj).run();
                return;
            case 2:
                hx5 hx5Var = (hx5) obj;
                if (hx5Var.p0 != null && (bx5Var = hx5Var.m) != null && bx5Var.isShowing()) {
                    int[] iArr = new int[2];
                    hx5Var.p0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = hx5Var.s0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        hx5Var.R();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                iyc iycVar = (iyc) obj;
                if (iycVar.i1) {
                    iycVar.h0();
                    return;
                }
                return;
            default:
                q0d q0dVar = (q0d) obj;
                PopupWindow popupWindow = q0dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    q0dVar.c();
                    return;
                }
                return;
        }
    }
}
