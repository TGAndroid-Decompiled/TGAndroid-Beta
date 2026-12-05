package defpackage;

import android.os.Handler;
import java.util.ArrayList;
public final class gob {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public gob(Handler handler) {
        this.a = handler;
    }

    public static fob d() {
        fob fobVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            if (arrayList.isEmpty()) {
                fobVar = new Object();
            } else {
                fobVar = (fob) arrayList.remove(arrayList.size() - 1);
            }
        }
        return fobVar;
    }

    public final fob a(int i) {
        fob d = d();
        d.a = this.a.obtainMessage(i);
        return d;
    }

    public final fob b(int i, int i2, int i3) {
        fob d = d();
        d.a = this.a.obtainMessage(i, i2, i3);
        return d;
    }

    public final fob c(int i, Object obj) {
        fob d = d();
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
        q4f.f(z);
        this.a.removeMessages(i);
    }

    public final void h(int i) {
        this.a.sendEmptyMessage(i);
    }
}
