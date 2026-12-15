package defpackage;

import android.os.Handler;
import java.util.ArrayList;
public final class erb {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public erb(Handler handler) {
        this.a = handler;
    }

    public static drb d() {
        drb drbVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            if (arrayList.isEmpty()) {
                drbVar = new Object();
            } else {
                drbVar = (drb) arrayList.remove(arrayList.size() - 1);
            }
        }
        return drbVar;
    }

    public final drb a(int i) {
        drb d = d();
        d.a = this.a.obtainMessage(i);
        return d;
    }

    public final drb b(int i, int i2, int i3) {
        drb d = d();
        d.a = this.a.obtainMessage(i, i2, i3);
        return d;
    }

    public final drb c(int i, Object obj) {
        drb d = d();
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
        o7f.f(z);
        this.a.removeMessages(i);
    }

    public final void h(int i) {
        this.a.sendEmptyMessage(i);
    }
}
