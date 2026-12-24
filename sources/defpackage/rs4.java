package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
public final class rs4 implements Runnable {
    public final byte a;
    public final ss4 b;

    public rs4(ss4 ss4Var, byte b) {
        this.a = b;
        this.b = ss4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ss4 ss4Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = ss4Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            default:
                ss4Var.a();
                View view = ss4Var.d;
                if (view.isEnabled() && !view.isLongClickable() && ss4Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    ss4Var.h = true;
                    return;
                }
                return;
        }
    }
}
