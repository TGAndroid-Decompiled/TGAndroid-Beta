package defpackage;

import android.os.Handler;
import java.util.ArrayList;
public final class a0c {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public a0c(Handler handler) {
        this.a = handler;
    }

    public static zzb e() {
        zzb zzbVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            if (arrayList.isEmpty()) {
                zzbVar = new Object();
            } else {
                zzbVar = (zzb) arrayList.remove(arrayList.size() - 1);
            }
        }
        return zzbVar;
    }

    public final zzb a(int i) {
        zzb e = e();
        e.a = this.a.obtainMessage(i);
        return e;
    }

    public final zzb b(int i, int i2, int i3) {
        zzb e = e();
        e.a = this.a.obtainMessage(i, i2, i3);
        return e;
    }

    public final zzb c(int i, Object obj) {
        zzb e = e();
        e.a = this.a.obtainMessage(i, obj);
        return e;
    }

    public final zzb d(Object obj, int i, int i2, int i3) {
        zzb e = e();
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
        tjf.f(z);
        this.a.removeMessages(i);
    }

    public final void j(int i) {
        this.a.sendEmptyMessage(i);
    }

    public final void k(int i, int i2) {
        this.a.sendEmptyMessageDelayed(i, i2);
    }
}
