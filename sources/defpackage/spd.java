package defpackage;

import android.os.Looper;
import java.util.Locale;
public final class spd {
    public static final Object i = new Object();
    public final el6 a;
    public final int b;
    public final String c;
    public dpd g;
    public dua h;
    public long e = -1;
    public long f = 0;
    public final di9 d = new di9(Looper.getMainLooper(), (byte) 3);

    public spd(long j, String str) {
        this.b = (int) j;
        this.c = str;
        this.a = new el6("RequestTracker", str);
    }

    public final void a(long j, dpd dpdVar) {
        dpd dpdVar2;
        long j2;
        long j3;
        long currentTimeMillis = System.currentTimeMillis();
        Object obj = i;
        synchronized (obj) {
            dpdVar2 = this.g;
            j2 = this.e;
            j3 = this.f;
            this.e = j;
            this.g = dpdVar;
            this.f = currentTimeMillis;
        }
        if (dpdVar2 != null) {
            dpdVar2.i(this.c, j2, j3, currentTimeMillis);
        }
        synchronized (obj) {
            dua duaVar = this.h;
            if (duaVar != null) {
                this.d.removeCallbacks(duaVar);
            }
            dua duaVar2 = new dua(this, (byte) 28);
            this.h = duaVar2;
            this.d.postDelayed(duaVar2, this.b);
        }
    }

    public final void b(long j, int i2, ood oodVar) {
        synchronized (i) {
            if (c(j)) {
                Locale locale = Locale.ROOT;
                e(i2, oodVar, "request " + j + " completed");
            }
        }
    }

    public final boolean c(long j) {
        boolean z;
        synchronized (i) {
            long j2 = this.e;
            z = false;
            if (j2 != -1 && j2 == j) {
                z = true;
            }
        }
        return z;
    }

    public final boolean d() {
        boolean z;
        synchronized (i) {
            if (this.e != -1) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    public final void e(int i2, ood oodVar, String str) {
        this.a.b(str, new Object[0]);
        Object obj = i;
        synchronized (obj) {
            if (this.g != null) {
                long currentTimeMillis = System.currentTimeMillis();
                dpd dpdVar = this.g;
                n7f.h(dpdVar);
                dpdVar.g(this.c, this.e, i2, oodVar, this.f, currentTimeMillis);
            }
            this.e = -1L;
            this.g = null;
            synchronized (obj) {
                dua duaVar = this.h;
                if (duaVar != null) {
                    this.d.removeCallbacks(duaVar);
                    this.h = null;
                }
            }
        }
    }

    public final boolean f(int i2) {
        synchronized (i) {
            if (d()) {
                Locale locale = Locale.ROOT;
                long j = this.e;
                e(i2, null, "clearing request " + j);
                return true;
            }
            return false;
        }
    }
}
