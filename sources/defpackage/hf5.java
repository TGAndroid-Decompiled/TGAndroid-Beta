package defpackage;

import android.graphics.Point;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import org.telegram.ui.LaunchActivity;
public final class hf5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final byte a;
    public final Object b;

    public hf5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onGlobalLayout() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((dn4) obj).run();
                return;
            case 1:
                ((k96) obj).d();
                return;
            case 2:
                String str = LaunchActivity.G1;
                int measuredHeight = ((View) obj).getMeasuredHeight();
                StringBuilder m = le9.m(measuredHeight, "height = ", " displayHeight = ");
                Point point = cm.q;
                y40.q(point.y, m);
                int i = (measuredHeight - cm.n) - cm.m;
                if (i > cm.M(100.0f) && i < point.y && cm.M(100.0f) + i > point.y) {
                    point.y = i;
                    if (g31.a) {
                        y40.q(point.y, new StringBuilder("fix display size y to "));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                f9c f9cVar = (f9c) obj;
                f9cVar.U = SystemClock.elapsedRealtime() + 1500;
                f9cVar.p0.invalidate();
                return;
            default:
                igd igdVar = (igd) obj;
                PopupWindow popupWindow = igdVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    igdVar.c();
                    return;
                }
                return;
        }
    }
}
