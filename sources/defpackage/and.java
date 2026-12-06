package defpackage;

import android.os.Looper;
import java.util.Locale;
public final class and {
    public static final Object i = new Object();
    public final zi6 a;
    public final int b;
    public final String c;
    public lmd g;
    public jra h;
    public long e = -1;
    public long f = 0;
    public final ag9 d = new ag9(Looper.getMainLooper(), (byte) 3);

    public and(long j, String str) {
        this.b = (int) j;
        this.c = str;
        this.a = new zi6("RequestTracker", str);
    }

    public final void a(long j, lmd lmdVar) {
        lmd lmdVar2;
        long j2;
        long j3;
        long currentTimeMillis = System.currentTimeMillis();
        Object obj = i;
        synchronized (obj) {
            lmdVar2 = this.g;
            j2 = this.e;
            j3 = this.f;
            this.e = j;
            this.g = lmdVar;
            this.f = currentTimeMillis;
        }
        if (lmdVar2 != null) {
            lmdVar2.s0(this.c, j2, j3, currentTimeMillis);
        }
        synchronized (obj) {
            jra jraVar = this.h;
            if (jraVar != null) {
                this.d.removeCallbacks(jraVar);
            }
            jra jraVar2 = new jra(this, (byte) 28);
            this.h = jraVar2;
            this.d.postDelayed(jraVar2, this.b);
        }
    }

    public final void b(long j, int i2, wld wldVar) {
        synchronized (i) {
            if (c(j)) {
                Locale locale = Locale.ROOT;
                e(i2, wldVar, "request " + j + " completed");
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

    public final void e(int i2, wld wldVar, String str) {
        this.a.b(str, new Object[0]);
        Object obj = i;
        synchronized (obj) {
            if (this.g != null) {
                long currentTimeMillis = System.currentTimeMillis();
                lmd lmdVar = this.g;
                r4f.h(lmdVar);
                lmdVar.a0(this.c, this.e, i2, wldVar, this.f, currentTimeMillis);
            }
            this.e = -1L;
            this.g = null;
            synchronized (obj) {
                jra jraVar = this.h;
                if (jraVar != null) {
                    this.d.removeCallbacks(jraVar);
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
