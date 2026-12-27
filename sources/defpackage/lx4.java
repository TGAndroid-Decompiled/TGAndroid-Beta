package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
public final class lx4 implements Runnable {
    public final byte a;
    public final mx4 b;

    public lx4(mx4 mx4Var, byte b) {
        this.a = b;
        this.b = mx4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mx4 mx4Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = mx4Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            default:
                mx4Var.a();
                View view = mx4Var.d;
                if (view.isEnabled() && !view.isLongClickable() && mx4Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    mx4Var.h = true;
                    return;
                }
                return;
        }
    }
}
