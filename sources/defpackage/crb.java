package defpackage;

import android.os.Handler;
import java.util.ArrayList;
public final class crb {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public crb(Handler handler) {
        this.a = handler;
    }

    public static brb d() {
        brb brbVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            if (arrayList.isEmpty()) {
                brbVar = new Object();
            } else {
                brbVar = (brb) arrayList.remove(arrayList.size() - 1);
            }
        }
        return brbVar;
    }

    public final brb a(int i) {
        brb d = d();
        d.a = this.a.obtainMessage(i);
        return d;
    }

    public final brb b(int i, int i2, int i3) {
        brb d = d();
        d.a = this.a.obtainMessage(i, i2, i3);
        return d;
    }

    public final brb c(int i, Object obj) {
        brb d = d();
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
        m7f.f(z);
        this.a.removeMessages(i);
    }

    public final void h(int i) {
        this.a.sendEmptyMessage(i);
    }
}
