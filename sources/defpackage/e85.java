package defpackage;

import android.graphics.Point;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import org.telegram.ui.LaunchActivity;
public final class e85 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final byte a;
    public final Object b;

    public e85(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onGlobalLayout() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ph4) obj).run();
                return;
            case 1:
                ((o16) obj).d();
                return;
            case 2:
                String str = LaunchActivity.C1;
                int measuredHeight = ((View) obj).getMeasuredHeight();
                StringBuilder l = ep9.l(measuredHeight, "height = ", " displayHeight = ");
                Point point = pl.q;
                a10.q(point.y, l);
                int i = (measuredHeight - pl.n) - pl.m;
                if (i > pl.M(100.0f) && i < point.y && pl.M(100.0f) + i > point.y) {
                    point.y = i;
                    if (e21.a) {
                        a10.q(point.y, new StringBuilder("fix display size y to "));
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
                l1d l1dVar = (l1d) obj;
                PopupWindow popupWindow = l1dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    l1dVar.c();
                    return;
                }
                return;
        }
    }
}
