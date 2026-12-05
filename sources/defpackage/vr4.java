package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
public final class vr4 implements Runnable {
    public final byte a;
    public final wr4 b;

    public vr4(wr4 wr4Var, byte b) {
        this.a = b;
        this.b = wr4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wr4 wr4Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = wr4Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            default:
                wr4Var.a();
                View view = wr4Var.d;
                if (view.isEnabled() && !view.isLongClickable() && wr4Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    wr4Var.h = true;
                    return;
                }
                return;
        }
    }
}
