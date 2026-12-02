package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
public final class mr4 implements Runnable {
    public final byte a;
    public final nr4 b;

    public mr4(nr4 nr4Var, byte b) {
        this.a = b;
        this.b = nr4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nr4 nr4Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = nr4Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            default:
                nr4Var.a();
                View view = nr4Var.d;
                if (view.isEnabled() && !view.isLongClickable() && nr4Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    nr4Var.h = true;
                    return;
                }
                return;
        }
    }
}
