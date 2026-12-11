package defpackage;

import android.os.Handler;
import java.util.ArrayList;
public final class gpb {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public gpb(Handler handler) {
        this.a = handler;
    }

    public static fpb d() {
        fpb fpbVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            if (arrayList.isEmpty()) {
                fpbVar = new Object();
            } else {
                fpbVar = (fpb) arrayList.remove(arrayList.size() - 1);
            }
        }
        return fpbVar;
    }

    public final fpb a(int i) {
        fpb d = d();
        d.a = this.a.obtainMessage(i);
        return d;
    }

    public final fpb b(int i, int i2, int i3) {
        fpb d = d();
        d.a = this.a.obtainMessage(i, i2, i3);
        return d;
    }

    public final fpb c(int i, Object obj) {
        fpb d = d();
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
        g5f.f(z);
        this.a.removeMessages(i);
    }

    public final void h(int i) {
        this.a.sendEmptyMessage(i);
    }
}
