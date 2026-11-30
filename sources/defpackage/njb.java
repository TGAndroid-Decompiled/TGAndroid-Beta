package defpackage;

import android.os.Handler;
import java.util.ArrayList;
public final class njb {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public njb(Handler handler) {
        this.a = handler;
    }

    public static mjb d() {
        mjb mjbVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            if (arrayList.isEmpty()) {
                mjbVar = new Object();
            } else {
                mjbVar = (mjb) arrayList.remove(arrayList.size() - 1);
            }
        }
        return mjbVar;
    }

    public final mjb a(int i) {
        mjb d = d();
        d.a = this.a.obtainMessage(i);
        return d;
    }

    public final mjb b(int i, int i2, int i3) {
        mjb d = d();
        d.a = this.a.obtainMessage(i, i2, i3);
        return d;
    }

    public final mjb c(int i, Object obj) {
        mjb d = d();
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
        yye.f(z);
        this.a.removeMessages(i);
    }

    public final void h(int i) {
        this.a.sendEmptyMessage(i);
    }
}
