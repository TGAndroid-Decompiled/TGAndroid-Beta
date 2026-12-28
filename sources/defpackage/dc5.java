package defpackage;

import android.graphics.Point;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import org.telegram.ui.LaunchActivity;
public final class dc5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final byte a;
    public final Object b;

    public dc5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onGlobalLayout() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((rj4) obj).run();
                return;
            case 1:
                ((n46) obj).d();
                return;
            case 2:
                String str = LaunchActivity.I1;
                int measuredHeight = ((View) obj).getMeasuredHeight();
                StringBuilder m = emb.m(measuredHeight, "height = ", " displayHeight = ");
                Point point = nm.q;
                h50.q(point.y, m);
                int i = (measuredHeight - nm.n) - nm.m;
                if (i > nm.M(100.0f) && i < point.y && nm.M(100.0f) + i > point.y) {
                    point.y = i;
                    if (y21.a) {
                        h50.q(point.y, new StringBuilder("fix display size y to "));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ple pleVar = (ple) obj;
                pleVar.U = SystemClock.elapsedRealtime() + 1500;
                pleVar.p0.invalidate();
                return;
            default:
                psf psfVar = (psf) obj;
                PopupWindow popupWindow = psfVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    psfVar.c();
                    return;
                }
                return;
        }
    }
}
