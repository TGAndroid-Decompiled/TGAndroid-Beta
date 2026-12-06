package defpackage;

import android.graphics.Point;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import org.telegram.ui.LaunchActivity;
public final class s85 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final byte a;
    public final Object b;

    public s85(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onGlobalLayout() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ei4) obj).run();
                return;
            case 1:
                ((c26) obj).d();
                return;
            case 2:
                String str = LaunchActivity.C1;
                int measuredHeight = ((View) obj).getMeasuredHeight();
                StringBuilder m = to9.m(measuredHeight, "height = ", " displayHeight = ");
                Point point = ul.q;
                f10.q(point.y, m);
                int i = (measuredHeight - ul.n) - ul.m;
                if (i > ul.M(100.0f) && i < point.y && ul.M(100.0f) + i > point.y) {
                    point.y = i;
                    if (j21.a) {
                        f10.q(point.y, new StringBuilder("fix display size y to "));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                jyb jybVar = (jyb) obj;
                jybVar.R = SystemClock.elapsedRealtime() + 1500;
                jybVar.m0.invalidate();
                return;
            default:
                i3d i3dVar = (i3d) obj;
                PopupWindow popupWindow = i3dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    i3dVar.c();
                    return;
                }
                return;
        }
    }
}
