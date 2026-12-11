package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
public final class bs4 implements Runnable {
    public final byte a;
    public final cs4 b;

    public bs4(cs4 cs4Var, byte b) {
        this.a = b;
        this.b = cs4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cs4 cs4Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = cs4Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            default:
                cs4Var.a();
                View view = cs4Var.d;
                if (view.isEnabled() && !view.isLongClickable() && cs4Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    cs4Var.h = true;
                    return;
                }
                return;
        }
    }
}
