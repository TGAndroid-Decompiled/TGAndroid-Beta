package defpackage;

import android.os.Handler;
import java.util.ArrayList;
public final class cpb {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public cpb(Handler handler) {
        this.a = handler;
    }

    public static bpb e() {
        bpb bpbVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            if (arrayList.isEmpty()) {
                bpbVar = new Object();
            } else {
                bpbVar = (bpb) arrayList.remove(arrayList.size() - 1);
            }
        }
        return bpbVar;
    }

    public final bpb a(int i) {
        bpb e = e();
        e.a = this.a.obtainMessage(i);
        return e;
    }

    public final bpb b(int i, int i2, int i3) {
        bpb e = e();
        e.a = this.a.obtainMessage(i, i2, i3);
        return e;
    }

    public final bpb c(int i, Object obj) {
        bpb e = e();
        e.a = this.a.obtainMessage(i, obj);
        return e;
    }

    public final bpb d(Object obj, int i, int i2, int i3) {
        bpb e = e();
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
        evh.f(z);
        this.a.removeMessages(i);
    }

    public final void j(int i) {
        this.a.sendEmptyMessage(i);
    }

    public final void k(int i, int i2) {
        this.a.sendEmptyMessageDelayed(i, i2);
    }
}
