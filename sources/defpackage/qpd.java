package defpackage;

import android.os.Looper;
import java.util.Locale;
public final class qpd {
    public static final Object i = new Object();
    public final cl6 a;
    public final int b;
    public final String c;
    public bpd g;
    public bua h;
    public long e = -1;
    public long f = 0;
    public final bi9 d = new bi9(Looper.getMainLooper(), (byte) 3);

    public qpd(long j, String str) {
        this.b = (int) j;
        this.c = str;
        this.a = new cl6("RequestTracker", str);
    }

    public final void a(long j, bpd bpdVar) {
        bpd bpdVar2;
        long j2;
        long j3;
        long currentTimeMillis = System.currentTimeMillis();
        Object obj = i;
        synchronized (obj) {
            bpdVar2 = this.g;
            j2 = this.e;
            j3 = this.f;
            this.e = j;
            this.g = bpdVar;
            this.f = currentTimeMillis;
        }
        if (bpdVar2 != null) {
            bpdVar2.i(this.c, j2, j3, currentTimeMillis);
        }
        synchronized (obj) {
            bua buaVar = this.h;
            if (buaVar != null) {
                this.d.removeCallbacks(buaVar);
            }
            bua buaVar2 = new bua(this, (byte) 28);
            this.h = buaVar2;
            this.d.postDelayed(buaVar2, this.b);
        }
    }

    public final void b(long j, int i2, mod modVar) {
        synchronized (i) {
            if (c(j)) {
                Locale locale = Locale.ROOT;
                e(i2, modVar, "request " + j + " completed");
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

    public final void e(int i2, mod modVar, String str) {
        this.a.b(str, new Object[0]);
        Object obj = i;
        synchronized (obj) {
            if (this.g != null) {
                long currentTimeMillis = System.currentTimeMillis();
                bpd bpdVar = this.g;
                l7f.h(bpdVar);
                bpdVar.g(this.c, this.e, i2, modVar, this.f, currentTimeMillis);
            }
            this.e = -1L;
            this.g = null;
            synchronized (obj) {
                bua buaVar = this.h;
                if (buaVar != null) {
                    this.d.removeCallbacks(buaVar);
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
