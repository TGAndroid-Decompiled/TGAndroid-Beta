package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
public final class ds4 implements Runnable {
    public final byte a;
    public final es4 b;

    public ds4(es4 es4Var, byte b) {
        this.a = b;
        this.b = es4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        es4 es4Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = es4Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            default:
                es4Var.a();
                View view = es4Var.d;
                if (view.isEnabled() && !view.isLongClickable() && es4Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    es4Var.h = true;
                    return;
                }
                return;
        }
    }
}
