package defpackage;

import android.graphics.Point;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import org.telegram.ui.LaunchActivity;
public final class ta5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final byte a;
    public final Object b;

    public ta5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onGlobalLayout() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((pj4) obj).run();
                return;
            case 1:
                ((g46) obj).d();
                return;
            case 2:
                String str = LaunchActivity.D1;
                int measuredHeight = ((View) obj).getMeasuredHeight();
                StringBuilder l = ss9.l(measuredHeight, "height = ", " displayHeight = ");
                Point point = bm.q;
                o40.q(point.y, l);
                int i = (measuredHeight - bm.n) - bm.m;
                if (i > bm.M(100.0f) && i < point.y && bm.M(100.0f) + i > point.y) {
                    point.y = i;
                    if (o21.a) {
                        o40.q(point.y, new StringBuilder("fix display size y to "));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                a1c a1cVar = (a1c) obj;
                a1cVar.R = SystemClock.elapsedRealtime() + 1500;
                a1cVar.m0.invalidate();
                return;
            default:
                a6d a6dVar = (a6d) obj;
                PopupWindow popupWindow = a6dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    a6dVar.c();
                    return;
                }
                return;
        }
    }
}
