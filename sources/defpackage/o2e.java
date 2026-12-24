package defpackage;

import android.os.Looper;
import java.util.Locale;
public final class o2e {
    public static final Object i = new Object();
    public final sr6 a;
    public final int b;
    public final String c;
    public z1e g;
    public l3b h;
    public long e = -1;
    public long f = 0;
    public final rq9 d = new rq9(Looper.getMainLooper(), (byte) 3);

    public o2e(long j, String str) {
        this.b = (int) j;
        this.c = str;
        this.a = new sr6("RequestTracker", str);
    }

    public final void a(long j, z1e z1eVar) {
        z1e z1eVar2;
        long j2;
        long j3;
        long currentTimeMillis = System.currentTimeMillis();
        Object obj = i;
        synchronized (obj) {
            z1eVar2 = this.g;
            j2 = this.e;
            j3 = this.f;
            this.e = j;
            this.g = z1eVar;
            this.f = currentTimeMillis;
        }
        if (z1eVar2 != null) {
            z1eVar2.l(this.c, j2, j3, currentTimeMillis);
        }
        synchronized (obj) {
            l3b l3bVar = this.h;
            if (l3bVar != null) {
                this.d.removeCallbacks(l3bVar);
            }
            l3b l3bVar2 = new l3b(this, (byte) 29);
            this.h = l3bVar2;
            this.d.postDelayed(l3bVar2, this.b);
        }
    }

    public final void b(long j, int i2, npd npdVar) {
        synchronized (i) {
            if (c(j)) {
                Locale locale = Locale.ROOT;
                e(i2, npdVar, "request " + j + " completed");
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

    public final void e(int i2, npd npdVar, String str) {
        this.a.b(str, new Object[0]);
        Object obj = i;
        synchronized (obj) {
            if (this.g != null) {
                long currentTimeMillis = System.currentTimeMillis();
                z1e z1eVar = this.g;
                zkf.h(z1eVar);
                z1eVar.m(this.c, this.e, i2, npdVar, this.f, currentTimeMillis);
            }
            this.e = -1L;
            this.g = null;
            synchronized (obj) {
                l3b l3bVar = this.h;
                if (l3bVar != null) {
                    this.d.removeCallbacks(l3bVar);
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
