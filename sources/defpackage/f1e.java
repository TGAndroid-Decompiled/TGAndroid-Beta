package defpackage;

import android.os.Looper;
import java.util.Locale;
public final class f1e {
    public static final Object i = new Object();
    public final pr6 a;
    public final int b;
    public final String c;
    public q0e g;
    public l2b h;
    public long e = -1;
    public long f = 0;
    public final rp9 d = new rp9(Looper.getMainLooper(), (byte) 3);

    public f1e(long j, String str) {
        this.b = (int) j;
        this.c = str;
        this.a = new pr6("RequestTracker", str);
    }

    public final void a(long j, q0e q0eVar) {
        q0e q0eVar2;
        long j2;
        long j3;
        long currentTimeMillis = System.currentTimeMillis();
        Object obj = i;
        synchronized (obj) {
            q0eVar2 = this.g;
            j2 = this.e;
            j3 = this.f;
            this.e = j;
            this.g = q0eVar;
            this.f = currentTimeMillis;
        }
        if (q0eVar2 != null) {
            q0eVar2.l(this.c, j2, j3, currentTimeMillis);
        }
        synchronized (obj) {
            l2b l2bVar = this.h;
            if (l2bVar != null) {
                this.d.removeCallbacks(l2bVar);
            }
            l2b l2bVar2 = new l2b(this, (byte) 29);
            this.h = l2bVar2;
            this.d.postDelayed(l2bVar2, this.b);
        }
    }

    public final void b(long j, int i2, dod dodVar) {
        synchronized (i) {
            if (c(j)) {
                Locale locale = Locale.ROOT;
                e(i2, dodVar, "request " + j + " completed");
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

    public final void e(int i2, dod dodVar, String str) {
        this.a.b(str, new Object[0]);
        Object obj = i;
        synchronized (obj) {
            if (this.g != null) {
                long currentTimeMillis = System.currentTimeMillis();
                q0e q0eVar = this.g;
                rjf.h(q0eVar);
                q0eVar.m(this.c, this.e, i2, dodVar, this.f, currentTimeMillis);
            }
            this.e = -1L;
            this.g = null;
            synchronized (obj) {
                l2b l2bVar = this.h;
                if (l2bVar != null) {
                    this.d.removeCallbacks(l2bVar);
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
