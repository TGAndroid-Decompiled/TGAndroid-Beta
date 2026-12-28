package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
public final class mt4 implements Runnable {
    public final byte a;
    public final nt4 b;

    public mt4(nt4 nt4Var, byte b) {
        this.a = b;
        this.b = nt4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nt4 nt4Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = nt4Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            default:
                nt4Var.a();
                View view = nt4Var.d;
                if (view.isEnabled() && !view.isLongClickable() && nt4Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    nt4Var.h = true;
                    return;
                }
                return;
        }
    }
}
