package defpackage;

import android.graphics.Point;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import org.telegram.ui.LaunchActivity;
public final class j75 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final byte a;
    public final Object b;

    public j75(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onGlobalLayout() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ug4) obj).run();
                return;
            case 1:
                ((t06) obj).d();
                return;
            case 2:
                String str = LaunchActivity.C1;
                int measuredHeight = ((View) obj).getMeasuredHeight();
                StringBuilder l = mm9.l(measuredHeight, "height = ", " displayHeight = ");
                Point point = gl.q;
                m00.q(point.y, l);
                int i = (measuredHeight - gl.n) - gl.m;
                if (i > gl.M(100.0f) && i < point.y && gl.M(100.0f) + i > point.y) {
                    point.y = i;
                    if (r11.a) {
                        m00.q(point.y, new StringBuilder("fix display size y to "));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                svb svbVar = (svb) obj;
                svbVar.R = SystemClock.elapsedRealtime() + 1500;
                svbVar.m0.invalidate();
                return;
            default:
                p0d p0dVar = (p0d) obj;
                PopupWindow popupWindow = p0dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    p0dVar.c();
                    return;
                }
                return;
        }
    }
}
