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
        gy5 gy5Var;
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
                ((ai4) obj).run();
                return;
            case 2:
                ny5 ny5Var = (ny5) obj;
                if (ny5Var.w0 != null && (gy5Var = ny5Var.m) != null && gy5Var.isShowing()) {
                    int[] iArr = new int[2];
                    ny5Var.w0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = ny5Var.z0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        ny5Var.R();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                t0d t0dVar = (t0d) obj;
                if (t0dVar.i1) {
                    t0dVar.h0();
                    return;
                }
                return;
            default:
                b3d b3dVar = (b3d) obj;
                PopupWindow popupWindow = b3dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    b3dVar.c();
                    return;
                }
                return;
        }
    }
}
