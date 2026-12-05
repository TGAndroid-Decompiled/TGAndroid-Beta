package defpackage;

import android.graphics.Point;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import org.telegram.ui.LaunchActivity;
public final class m85 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final byte a;
    public final Object b;

    public m85(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onGlobalLayout() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ai4) obj).run();
                return;
            case 1:
                ((x16) obj).d();
                return;
            case 2:
                String str = LaunchActivity.C1;
                int measuredHeight = ((View) obj).getMeasuredHeight();
                StringBuilder l = io9.l(measuredHeight, "height = ", " displayHeight = ");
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
                cyb cybVar = (cyb) obj;
                cybVar.R = SystemClock.elapsedRealtime() + 1500;
                cybVar.m0.invalidate();
                return;
            default:
                b3d b3dVar = (b3d) obj;
                PopupWindow popupWindow = b3dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    b3dVar.c();
                    return;
                }
                return;
        }
    }
}
