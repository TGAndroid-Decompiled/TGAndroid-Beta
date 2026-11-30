package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
public final class rp4 implements Runnable {
    public final byte a;
    public final sp4 b;

    public rp4(sp4 sp4Var, byte b) {
        this.a = b;
        this.b = sp4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sp4 sp4Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = sp4Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            default:
                sp4Var.a();
                View view = sp4Var.d;
                if (view.isEnabled() && !view.isLongClickable() && sp4Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    sp4Var.h = true;
                    return;
                }
                return;
        }
    }
}
