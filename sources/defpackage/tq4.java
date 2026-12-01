package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
public final class tq4 implements Runnable {
    public final byte a;
    public final uq4 b;

    public tq4(uq4 uq4Var, byte b) {
        this.a = b;
        this.b = uq4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uq4 uq4Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = uq4Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            default:
                uq4Var.a();
                View view = uq4Var.d;
                if (view.isEnabled() && !view.isLongClickable() && uq4Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    uq4Var.h = true;
                    return;
                }
                return;
        }
    }
}
