package defpackage;

import android.graphics.Point;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import org.telegram.ui.LaunchActivity;
public final class c85 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final byte a;
    public final Object b;

    public c85(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onGlobalLayout() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((oh4) obj).run();
                return;
            case 1:
                ((m16) obj).d();
                return;
            case 2:
                String str = LaunchActivity.C1;
                int measuredHeight = ((View) obj).getMeasuredHeight();
                StringBuilder m = cn9.m(measuredHeight, "height = ", " displayHeight = ");
                Point point = ol.q;
                z00.q(point.y, m);
                int i = (measuredHeight - ol.n) - ol.m;
                if (i > ol.M(100.0f) && i < point.y && ol.M(100.0f) + i > point.y) {
                    point.y = i;
                    if (d21.a) {
                        z00.q(point.y, new StringBuilder("fix display size y to "));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                mwb mwbVar = (mwb) obj;
                mwbVar.R = SystemClock.elapsedRealtime() + 1500;
                mwbVar.m0.invalidate();
                return;
            default:
                k1d k1dVar = (k1d) obj;
                PopupWindow popupWindow = k1dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    k1dVar.c();
                    return;
                }
                return;
        }
    }
}
