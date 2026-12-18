package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
public final class nw4 implements Runnable {
    public final byte a;
    public final ow4 b;

    public nw4(ow4 ow4Var, byte b) {
        this.a = b;
        this.b = ow4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ow4 ow4Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = ow4Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            default:
                ow4Var.a();
                View view = ow4Var.d;
                if (view.isEnabled() && !view.isLongClickable() && ow4Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    ow4Var.h = true;
                    return;
                }
                return;
        }
    }
}
