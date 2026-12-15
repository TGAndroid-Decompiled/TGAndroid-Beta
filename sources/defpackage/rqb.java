package defpackage;

import android.os.Handler;
import java.util.ArrayList;
public final class rqb {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public rqb(Handler handler) {
        this.a = handler;
    }

    public static qqb d() {
        qqb qqbVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            if (arrayList.isEmpty()) {
                qqbVar = new Object();
            } else {
                qqbVar = (qqb) arrayList.remove(arrayList.size() - 1);
            }
        }
        return qqbVar;
    }

    public final qqb a(int i) {
        qqb d = d();
        d.a = this.a.obtainMessage(i);
        return d;
    }

    public final qqb b(int i, int i2, int i3) {
        qqb d = d();
        d.a = this.a.obtainMessage(i, i2, i3);
        return d;
    }

    public final qqb c(int i, Object obj) {
        qqb d = d();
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
        a7f.f(z);
        this.a.removeMessages(i);
    }

    public final void h(int i) {
        this.a.sendEmptyMessage(i);
    }
}
