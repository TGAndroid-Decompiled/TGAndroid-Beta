package defpackage;

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
public final class pe implements ViewTreeObserver.OnScrollChangedListener {
    public final byte a;
    public final Object b;

    public pe(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onScrollChanged() {
        boolean z;
        r66 r66Var;
        byte b = this.a;
        boolean z2 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                df dfVar = ((qe) obj).w;
                if (dfVar.f != null && dfVar.w.getScrollY() > dfVar.x.getTop()) {
                    z = true;
                } else {
                    z = false;
                }
                dfVar.j(0, z);
                if (dfVar.x0 != null) {
                    if (dfVar.w.getHeight() + dfVar.w.getScrollY() < dfVar.x.getBottom()) {
                        z2 = true;
                    }
                }
                dfVar.j(1, z2);
                dfVar.w.invalidate();
                return;
            case 1:
                ((jn4) obj).run();
                return;
            case 2:
                y66 y66Var = (y66) obj;
                if (y66Var.x0 != null && (r66Var = y66Var.m) != null && r66Var.isShowing()) {
                    int[] iArr = new int[2];
                    y66Var.x0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = y66Var.A0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        y66Var.R();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                uze uzeVar = (uze) obj;
                if (uzeVar.l1) {
                    uzeVar.h0();
                    return;
                }
                return;
            default:
                e2f e2fVar = (e2f) obj;
                PopupWindow popupWindow = e2fVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    e2fVar.c();
                    return;
                }
                return;
        }
    }
}
