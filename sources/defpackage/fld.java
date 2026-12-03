package defpackage;

import android.os.Looper;
import java.util.Locale;
public final class fld {
    public static final Object i = new Object();
    public final ki6 a;
    public final int b;
    public final String c;
    public qkd g;
    public ppa h;
    public long e = -1;
    public long f = 0;
    public final le9 d = new le9(Looper.getMainLooper(), (byte) 3);

    public fld(long j, String str) {
        this.b = (int) j;
        this.c = str;
        this.a = new ki6("RequestTracker", str);
    }

    public final void a(long j, qkd qkdVar) {
        qkd qkdVar2;
        long j2;
        long j3;
        long currentTimeMillis = System.currentTimeMillis();
        Object obj = i;
        synchronized (obj) {
            qkdVar2 = this.g;
            j2 = this.e;
            j3 = this.f;
            this.e = j;
            this.g = qkdVar;
            this.f = currentTimeMillis;
        }
        if (qkdVar2 != null) {
            qkdVar2.t0(this.c, j2, j3, currentTimeMillis);
        }
        synchronized (obj) {
            ppa ppaVar = this.h;
            if (ppaVar != null) {
                this.d.removeCallbacks(ppaVar);
            }
            ppa ppaVar2 = new ppa(this, (byte) 29);
            this.h = ppaVar2;
            this.d.postDelayed(ppaVar2, this.b);
        }
    }

    public final void b(long j, int i2, bkd bkdVar) {
        synchronized (i) {
            if (c(j)) {
                Locale locale = Locale.ROOT;
                e(i2, bkdVar, "request " + j + " completed");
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

    public final void e(int i2, bkd bkdVar, String str) {
        this.a.b(str, new Object[0]);
        Object obj = i;
        synchronized (obj) {
            if (this.g != null) {
                long currentTimeMillis = System.currentTimeMillis();
                qkd qkdVar = this.g;
                u2f.h(qkdVar);
                qkdVar.b0(this.c, this.e, i2, bkdVar, this.f, currentTimeMillis);
            }
            this.e = -1L;
            this.g = null;
            synchronized (obj) {
                ppa ppaVar = this.h;
                if (ppaVar != null) {
                    this.d.removeCallbacks(ppaVar);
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
