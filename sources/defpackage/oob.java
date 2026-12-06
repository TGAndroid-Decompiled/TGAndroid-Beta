package defpackage;

import android.os.Handler;
import java.util.ArrayList;
public final class oob {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public oob(Handler handler) {
        this.a = handler;
    }

    public static nob d() {
        nob nobVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            if (arrayList.isEmpty()) {
                nobVar = new Object();
            } else {
                nobVar = (nob) arrayList.remove(arrayList.size() - 1);
            }
        }
        return nobVar;
    }

    public final nob a(int i) {
        nob d = d();
        d.a = this.a.obtainMessage(i);
        return d;
    }

    public final nob b(int i, int i2, int i3) {
        nob d = d();
        d.a = this.a.obtainMessage(i, i2, i3);
        return d;
    }

    public final nob c(int i, Object obj) {
        nob d = d();
        d.a = this.a.obtainMessage(i, obj);
        return d;
    }

    public final void e(Runnable runnable) {
        this.a.post(runnable);
    }

    public final void f() {
        this.a.removeCallbacksAndMessages(null);
    }

    public final void g(int i) {
        boolean z;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        u4f.f(z);
        this.a.removeMessages(i);
    }

    public final void h(int i) {
        this.a.sendEmptyMessage(i);
    }
}
