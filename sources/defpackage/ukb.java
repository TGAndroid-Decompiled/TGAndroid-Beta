package defpackage;

import android.os.Handler;
import java.util.ArrayList;
public final class ukb {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public ukb(Handler handler) {
        this.a = handler;
    }

    public static tkb d() {
        tkb tkbVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            if (arrayList.isEmpty()) {
                tkbVar = new Object();
            } else {
                tkbVar = (tkb) arrayList.remove(arrayList.size() - 1);
            }
        }
        return tkbVar;
    }

    public final tkb a(int i) {
        tkb d = d();
        d.a = this.a.obtainMessage(i);
        return d;
    }

    public final tkb b(int i, int i2, int i3) {
        tkb d = d();
        d.a = this.a.obtainMessage(i, i2, i3);
        return d;
    }

    public final tkb c(int i, Object obj) {
        tkb d = d();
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
        u0f.f(z);
        this.a.removeMessages(i);
    }

    public final void h(int i) {
        this.a.sendEmptyMessage(i);
    }
}
