package defpackage;

import android.os.Handler;
import java.util.ArrayList;
public final class ktb {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public ktb(Handler handler) {
        this.a = handler;
    }

    public static jtb d() {
        jtb jtbVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            if (arrayList.isEmpty()) {
                jtbVar = new Object();
            } else {
                jtbVar = (jtb) arrayList.remove(arrayList.size() - 1);
            }
        }
        return jtbVar;
    }

    public final jtb a(int i) {
        jtb d = d();
        d.a = this.a.obtainMessage(i);
        return d;
    }

    public final jtb b(int i, int i2, int i3) {
        jtb d = d();
        d.a = this.a.obtainMessage(i, i2, i3);
        return d;
    }

    public final jtb c(int i, Object obj) {
        jtb d = d();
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
        uaf.f(z);
        this.a.removeMessages(i);
    }

    public final void h(int i) {
        this.a.sendEmptyMessage(i);
    }
}
