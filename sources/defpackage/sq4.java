package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
public final class sq4 implements Runnable {
    public final byte a;
    public final tq4 b;

    public sq4(tq4 tq4Var, byte b) {
        this.a = b;
        this.b = tq4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tq4 tq4Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = tq4Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            default:
                tq4Var.a();
                View view = tq4Var.d;
                if (view.isEnabled() && !view.isLongClickable() && tq4Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    tq4Var.h = true;
                    return;
                }
                return;
        }
    }
}
