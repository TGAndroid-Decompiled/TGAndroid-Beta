package defpackage;

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
public final class ne implements ViewTreeObserver.OnScrollChangedListener {
    public final byte a;
    public final Object b;

    public ne(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onScrollChanged() {
        boolean z;
        px5 px5Var;
        byte b = this.a;
        boolean z2 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                bf bfVar = ((oe) obj).w;
                if (bfVar.f != null && bfVar.w.getScrollY() > bfVar.x.getTop()) {
                    z = true;
                } else {
                    z = false;
                }
                bfVar.j(0, z);
                if (bfVar.x0 != null) {
                    if (bfVar.w.getHeight() + bfVar.w.getScrollY() < bfVar.x.getBottom()) {
                        z2 = true;
                    }
                }
                bfVar.j(1, z2);
                bfVar.w.invalidate();
                return;
            case 1:
                ((ih4) obj).run();
                return;
            case 2:
                wx5 wx5Var = (wx5) obj;
                if (wx5Var.x0 != null && (px5Var = wx5Var.m) != null && px5Var.isShowing()) {
                    int[] iArr = new int[2];
                    wx5Var.x0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = wx5Var.A0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        wx5Var.R();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                y1g y1gVar = (y1g) obj;
                if (y1gVar.l1) {
                    y1gVar.h0();
                    return;
                }
                return;
            default:
                d4g d4gVar = (d4g) obj;
                PopupWindow popupWindow = d4gVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    d4gVar.c();
                    return;
                }
                return;
        }
    }
}
