package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
public final class rx4 implements Runnable {
    public final byte a;
    public final sx4 b;

    public rx4(sx4 sx4Var, byte b) {
        this.a = b;
        this.b = sx4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sx4 sx4Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = sx4Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            default:
                sx4Var.a();
                View view = sx4Var.d;
                if (view.isEnabled() && !view.isLongClickable() && sx4Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    sx4Var.h = true;
                    return;
                }
                return;
        }
    }
}
