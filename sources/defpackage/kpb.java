package defpackage;

import android.os.Handler;
import java.util.ArrayList;
public final class kpb {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public kpb(Handler handler) {
        this.a = handler;
    }

    public static jpb d() {
        jpb jpbVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            if (arrayList.isEmpty()) {
                jpbVar = new Object();
            } else {
                jpbVar = (jpb) arrayList.remove(arrayList.size() - 1);
            }
        }
        return jpbVar;
    }

    public final jpb a(int i) {
        jpb d = d();
        d.a = this.a.obtainMessage(i);
        return d;
    }

    public final jpb b(int i, int i2, int i3) {
        jpb d = d();
        d.a = this.a.obtainMessage(i, i2, i3);
        return d;
    }

    public final jpb c(int i, Object obj) {
        jpb d = d();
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
        p5f.f(z);
        this.a.removeMessages(i);
    }

    public final void h(int i) {
        this.a.sendEmptyMessage(i);
    }
}
