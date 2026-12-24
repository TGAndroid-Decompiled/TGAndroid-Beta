package defpackage;

import android.os.Handler;
import java.util.ArrayList;
public final class h1c {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public h1c(Handler handler) {
        this.a = handler;
    }

    public static g1c e() {
        g1c g1cVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            if (arrayList.isEmpty()) {
                g1cVar = new Object();
            } else {
                g1cVar = (g1c) arrayList.remove(arrayList.size() - 1);
            }
        }
        return g1cVar;
    }

    public final g1c a(int i) {
        g1c e = e();
        e.a = this.a.obtainMessage(i);
        return e;
    }

    public final g1c b(int i, int i2, int i3) {
        g1c e = e();
        e.a = this.a.obtainMessage(i, i2, i3);
        return e;
    }

    public final g1c c(int i, Object obj) {
        g1c e = e();
        e.a = this.a.obtainMessage(i, obj);
        return e;
    }

    public final g1c d(Object obj, int i, int i2, int i3) {
        g1c e = e();
        e.a = this.a.obtainMessage(i, i2, i3, obj);
        return e;
    }

    public final void f(Runnable runnable) {
        this.a.post(runnable);
    }

    public final void g(Runnable runnable, long j) {
        this.a.postDelayed(runnable, j);
    }

    public final void h() {
        this.a.removeCallbacksAndMessages(null);
    }

    public final void i(int i) {
        boolean z;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        alf.f(z);
        this.a.removeMessages(i);
    }

    public final void j(int i) {
        this.a.sendEmptyMessage(i);
    }

    public final void k(int i, int i2) {
        this.a.sendEmptyMessageDelayed(i, i2);
    }
}
