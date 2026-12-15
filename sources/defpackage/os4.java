package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
public final class os4 implements Runnable {
    public final byte a;
    public final ps4 b;

    public os4(ps4 ps4Var, byte b) {
        this.a = b;
        this.b = ps4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ps4 ps4Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = ps4Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            default:
                ps4Var.a();
                View view = ps4Var.d;
                if (view.isEnabled() && !view.isLongClickable() && ps4Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    ps4Var.h = true;
                    return;
                }
                return;
        }
    }
}
