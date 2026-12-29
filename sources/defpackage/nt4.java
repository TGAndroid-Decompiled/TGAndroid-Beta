package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
public final class nt4 implements Runnable {
    public final byte a;
    public final ot4 b;

    public nt4(ot4 ot4Var, byte b) {
        this.a = b;
        this.b = ot4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ot4 ot4Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = ot4Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            default:
                ot4Var.a();
                View view = ot4Var.d;
                if (view.isEnabled() && !view.isLongClickable() && ot4Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    ot4Var.h = true;
                    return;
                }
                return;
        }
    }
}
