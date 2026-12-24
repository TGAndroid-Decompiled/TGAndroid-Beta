package defpackage;

import android.graphics.Point;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import org.telegram.ui.LaunchActivity;
public final class ab5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final byte a;
    public final Object b;

    public ab5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onGlobalLayout() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ui4) obj).run();
                return;
            case 1:
                ((r46) obj).d();
                return;
            case 2:
                String str = LaunchActivity.G1;
                int measuredHeight = ((View) obj).getMeasuredHeight();
                StringBuilder m = nu9.m(measuredHeight, "height = ", " displayHeight = ");
                Point point = bm.q;
                o40.q(point.y, m);
                int i = (measuredHeight - bm.n) - bm.m;
                if (i > bm.M(100.0f) && i < point.y && bm.M(100.0f) + i > point.y) {
                    point.y = i;
                    if (l21.a) {
                        o40.q(point.y, new StringBuilder("fix display size y to "));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                k3c k3cVar = (k3c) obj;
                k3cVar.R = SystemClock.elapsedRealtime() + 1500;
                k3cVar.m0.invalidate();
                return;
            default:
                h9d h9dVar = (h9d) obj;
                PopupWindow popupWindow = h9dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    h9dVar.c();
                    return;
                }
                return;
        }
    }
}
