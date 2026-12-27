package defpackage;

import android.graphics.Point;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import org.telegram.ui.LaunchActivity;
public final class ig5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final byte a;
    public final Object b;

    public ig5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onGlobalLayout() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((jn4) obj).run();
                return;
            case 1:
                ((ka6) obj).d();
                return;
            case 2:
                String str = LaunchActivity.I1;
                int measuredHeight = ((View) obj).getMeasuredHeight();
                StringBuilder l = ayb.l(measuredHeight, "height = ", " displayHeight = ");
                Point point = an.q;
                w50.q(point.y, l);
                int i = (measuredHeight - an.n) - an.m;
                if (i > an.M(100.0f) && i < point.y && an.M(100.0f) + i > point.y) {
                    point.y = i;
                    if (a41.a) {
                        w50.q(point.y, new StringBuilder("fix display size y to "));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                jud judVar = (jud) obj;
                judVar.U = SystemClock.elapsedRealtime() + 1500;
                judVar.p0.invalidate();
                return;
            default:
                e2f e2fVar = (e2f) obj;
                PopupWindow popupWindow = e2fVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    e2fVar.c();
                    return;
                }
                return;
        }
    }
}
