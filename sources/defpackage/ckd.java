package defpackage;

import android.os.Looper;
import java.util.Locale;
public final class ckd {
    public static final Object i = new Object();
    public final oh6 a;
    public final int b;
    public final String c;
    public njd g;
    public woa h;
    public long e = -1;
    public long f = 0;
    public final rd9 d = new rd9(Looper.getMainLooper(), (byte) 3);

    public ckd(long j, String str) {
        this.b = (int) j;
        this.c = str;
        this.a = new oh6("RequestTracker", str);
    }

    public final void a(long j, njd njdVar) {
        njd njdVar2;
        long j2;
        long j3;
        long currentTimeMillis = System.currentTimeMillis();
        Object obj = i;
        synchronized (obj) {
            njdVar2 = this.g;
            j2 = this.e;
            j3 = this.f;
            this.e = j;
            this.g = njdVar;
            this.f = currentTimeMillis;
        }
        if (njdVar2 != null) {
            njdVar2.u0(this.c, j2, j3, currentTimeMillis);
        }
        synchronized (obj) {
            woa woaVar = this.h;
            if (woaVar != null) {
                this.d.removeCallbacks(woaVar);
            }
            woa woaVar2 = new woa(this, (byte) 29);
            this.h = woaVar2;
            this.d.postDelayed(woaVar2, this.b);
        }
    }

    public final void b(long j, int i2, zid zidVar) {
        synchronized (i) {
            if (c(j)) {
                Locale locale = Locale.ROOT;
                e(i2, zidVar, "request " + j + " completed");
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

    public final void e(int i2, zid zidVar, String str) {
        this.a.b(str, new Object[0]);
        Object obj = i;
        synchronized (obj) {
            if (this.g != null) {
                long currentTimeMillis = System.currentTimeMillis();
                njd njdVar = this.g;
                t1f.h(njdVar);
                njdVar.c0(this.c, this.e, i2, zidVar, this.f, currentTimeMillis);
            }
            this.e = -1L;
            this.g = null;
            synchronized (obj) {
                woa woaVar = this.h;
                if (woaVar != null) {
                    this.d.removeCallbacks(woaVar);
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
