package defpackage;

import android.graphics.Point;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import org.telegram.ui.LaunchActivity;
public final class fc5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final byte a;
    public final Object b;

    public fc5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onGlobalLayout() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((oj4) obj).run();
                return;
            case 1:
                ((o46) obj).d();
                return;
            case 2:
                String str = LaunchActivity.I1;
                int measuredHeight = ((View) obj).getMeasuredHeight();
                StringBuilder m = mob.m(measuredHeight, "height = ", " displayHeight = ");
                Point point = nm.q;
                h50.q(point.y, m);
                int i = (measuredHeight - nm.n) - nm.m;
                if (i > nm.M(100.0f) && i < point.y && nm.M(100.0f) + i > point.y) {
                    point.y = i;
                    if (z21.a) {
                        h50.q(point.y, new StringBuilder("fix display size y to "));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ooe ooeVar = (ooe) obj;
                ooeVar.U = SystemClock.elapsedRealtime() + 1500;
                ooeVar.p0.invalidate();
                return;
            default:
                jwf jwfVar = (jwf) obj;
                PopupWindow popupWindow = jwfVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    jwfVar.c();
                    return;
                }
                return;
        }
    }
}
