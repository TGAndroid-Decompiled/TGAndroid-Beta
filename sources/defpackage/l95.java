package defpackage;

import android.graphics.Point;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import org.telegram.ui.LaunchActivity;
public final class l95 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final byte a;
    public final Object b;

    public l95(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onGlobalLayout() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ih4) obj).run();
                return;
            case 1:
                ((d16) obj).d();
                return;
            case 2:
                String str = LaunchActivity.I1;
                int measuredHeight = ((View) obj).getMeasuredHeight();
                StringBuilder n = loa.n(measuredHeight, "height = ", " displayHeight = ");
                Point point = pm.q;
                c50.q(point.y, n);
                int i = (measuredHeight - pm.n) - pm.m;
                if (i > pm.M(100.0f) && i < point.y && pm.M(100.0f) + i > point.y) {
                    point.y = i;
                    if (n21.a) {
                        c50.q(point.y, new StringBuilder("fix display size y to "));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                kxe kxeVar = (kxe) obj;
                kxeVar.U = SystemClock.elapsedRealtime() + 1500;
                kxeVar.p0.invalidate();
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
