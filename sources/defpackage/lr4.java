package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
public final class lr4 implements Runnable {
    public final byte a;
    public final mr4 b;

    public lr4(mr4 mr4Var, byte b) {
        this.a = b;
        this.b = mr4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mr4 mr4Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = mr4Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            default:
                mr4Var.a();
                View view = mr4Var.d;
                if (view.isEnabled() && !view.isLongClickable() && mr4Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    mr4Var.h = true;
                    return;
                }
                return;
        }
    }
}
