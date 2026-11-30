package defpackage;

import android.graphics.Point;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import org.telegram.ui.LaunchActivity;
public final class l65 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final byte a;
    public final Object b;

    public l65(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onGlobalLayout() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((uf4) obj).run();
                return;
            case 1:
                ((vz5) obj).d();
                return;
            case 2:
                String str = LaunchActivity.C1;
                int measuredHeight = ((View) obj).getMeasuredHeight();
                StringBuilder l = jl9.l(measuredHeight, "height = ", " displayHeight = ");
                Point point = hl.q;
                b00.q(point.y, l);
                int i = (measuredHeight - hl.n) - hl.m;
                if (i > hl.M(100.0f) && i < point.y && hl.M(100.0f) + i > point.y) {
                    point.y = i;
                    if (g11.a) {
                        b00.q(point.y, new StringBuilder("fix display size y to "));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                nub nubVar = (nub) obj;
                nubVar.R = SystemClock.elapsedRealtime() + 1500;
                nubVar.m0.invalidate();
                return;
            default:
                mzc mzcVar = (mzc) obj;
                PopupWindow popupWindow = mzcVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    mzcVar.c();
                    return;
                }
                return;
        }
    }
}
