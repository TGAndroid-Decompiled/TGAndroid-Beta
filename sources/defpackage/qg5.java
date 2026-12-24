package defpackage;

import android.graphics.Point;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import org.telegram.ui.LaunchActivity;
public final class qg5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final byte a;
    public final Object b;

    public qg5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onGlobalLayout() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((qn4) obj).run();
                return;
            case 1:
                ((sa6) obj).d();
                return;
            case 2:
                String str = LaunchActivity.J1;
                int measuredHeight = ((View) obj).getMeasuredHeight();
                StringBuilder k = xyb.k(measuredHeight, "height = ", " displayHeight = ");
                Point point = cn.q;
                y50.q(point.y, k);
                int i = (measuredHeight - cn.n) - cn.m;
                if (i > cn.M(100.0f) && i < point.y && cn.M(100.0f) + i > point.y) {
                    point.y = i;
                    if (g41.a) {
                        y50.q(point.y, new StringBuilder("fix display size y to "));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                hbc hbcVar = (hbc) obj;
                hbcVar.U = SystemClock.elapsedRealtime() + 1500;
                hbcVar.p0.invalidate();
                return;
            default:
                wid widVar = (wid) obj;
                PopupWindow popupWindow = widVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    widVar.c();
                    return;
                }
                return;
        }
    }
}
