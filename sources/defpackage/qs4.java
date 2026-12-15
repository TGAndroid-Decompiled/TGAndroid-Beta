package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
public final class qs4 implements Runnable {
    public final byte a;
    public final rs4 b;

    public qs4(rs4 rs4Var, byte b) {
        this.a = b;
        this.b = rs4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rs4 rs4Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = rs4Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            default:
                rs4Var.a();
                View view = rs4Var.d;
                if (view.isEnabled() && !view.isLongClickable() && rs4Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    rs4Var.h = true;
                    return;
                }
                return;
        }
    }
}
