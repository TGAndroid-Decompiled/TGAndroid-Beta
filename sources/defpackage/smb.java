package defpackage;

import android.os.Handler;
import java.util.ArrayList;
public final class smb {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public smb(Handler handler) {
        this.a = handler;
    }

    public static rmb d() {
        rmb rmbVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            if (arrayList.isEmpty()) {
                rmbVar = new Object();
            } else {
                rmbVar = (rmb) arrayList.remove(arrayList.size() - 1);
            }
        }
        return rmbVar;
    }

    public final rmb a(int i) {
        rmb d = d();
        d.a = this.a.obtainMessage(i);
        return d;
    }

    public final rmb b(int i, int i2, int i3) {
        rmb d = d();
        d.a = this.a.obtainMessage(i, i2, i3);
        return d;
    }

    public final rmb c(int i, Object obj) {
        rmb d = d();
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
        v2f.f(z);
        this.a.removeMessages(i);
    }

    public final void h(int i) {
        this.a.sendEmptyMessage(i);
    }
}
