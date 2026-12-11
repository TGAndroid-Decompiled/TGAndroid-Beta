package defpackage;

import android.os.Looper;
import java.util.Locale;
public final class mnd {
    public static final Object i = new Object();
    public final dk6 a;
    public final int b;
    public final String c;
    public xmd g;
    public osa h;
    public long e = -1;
    public long f = 0;
    public final vg9 d = new vg9(Looper.getMainLooper(), (byte) 3);

    public mnd(long j, String str) {
        this.b = (int) j;
        this.c = str;
        this.a = new dk6("RequestTracker", str);
    }

    public final void a(long j, xmd xmdVar) {
        xmd xmdVar2;
        long j2;
        long j3;
        long currentTimeMillis = System.currentTimeMillis();
        Object obj = i;
        synchronized (obj) {
            xmdVar2 = this.g;
            j2 = this.e;
            j3 = this.f;
            this.e = j;
            this.g = xmdVar;
            this.f = currentTimeMillis;
        }
        if (xmdVar2 != null) {
            xmdVar2.l(this.c, j2, j3, currentTimeMillis);
        }
        synchronized (obj) {
            osa osaVar = this.h;
            if (osaVar != null) {
                this.d.removeCallbacks(osaVar);
            }
            osa osaVar2 = new osa(this, (byte) 27);
            this.h = osaVar2;
            this.d.postDelayed(osaVar2, this.b);
        }
    }

    public final void b(long j, int i2, imd imdVar) {
        synchronized (i) {
            if (c(j)) {
                Locale locale = Locale.ROOT;
                e(i2, imdVar, "request " + j + " completed");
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

    public final void e(int i2, imd imdVar, String str) {
        this.a.b(str, new Object[0]);
        Object obj = i;
        synchronized (obj) {
            if (this.g != null) {
                long currentTimeMillis = System.currentTimeMillis();
                xmd xmdVar = this.g;
                f5f.h(xmdVar);
                xmdVar.h(this.c, this.e, i2, imdVar, this.f, currentTimeMillis);
            }
            this.e = -1L;
            this.g = null;
            synchronized (obj) {
                osa osaVar = this.h;
                if (osaVar != null) {
                    this.d.removeCallbacks(osaVar);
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
