package defpackage;

import android.os.Looper;
import java.util.Locale;
public final class opd {
    public static final Object i = new Object();
    public final bl6 a;
    public final int b;
    public final String c;
    public zod g;
    public aua h;
    public long e = -1;
    public long f = 0;
    public final ai9 d = new ai9(Looper.getMainLooper(), (byte) 3);

    public opd(long j, String str) {
        this.b = (int) j;
        this.c = str;
        this.a = new bl6("RequestTracker", str);
    }

    public final void a(long j, zod zodVar) {
        zod zodVar2;
        long j2;
        long j3;
        long currentTimeMillis = System.currentTimeMillis();
        Object obj = i;
        synchronized (obj) {
            zodVar2 = this.g;
            j2 = this.e;
            j3 = this.f;
            this.e = j;
            this.g = zodVar;
            this.f = currentTimeMillis;
        }
        if (zodVar2 != null) {
            zodVar2.i(this.c, j2, j3, currentTimeMillis);
        }
        synchronized (obj) {
            aua auaVar = this.h;
            if (auaVar != null) {
                this.d.removeCallbacks(auaVar);
            }
            aua auaVar2 = new aua(this, (byte) 28);
            this.h = auaVar2;
            this.d.postDelayed(auaVar2, this.b);
        }
    }

    public final void b(long j, int i2, kod kodVar) {
        synchronized (i) {
            if (c(j)) {
                Locale locale = Locale.ROOT;
                e(i2, kodVar, "request " + j + " completed");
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

    public final void e(int i2, kod kodVar, String str) {
        this.a.b(str, new Object[0]);
        Object obj = i;
        synchronized (obj) {
            if (this.g != null) {
                long currentTimeMillis = System.currentTimeMillis();
                zod zodVar = this.g;
                j7f.h(zodVar);
                zodVar.g(this.c, this.e, i2, kodVar, this.f, currentTimeMillis);
            }
            this.e = -1L;
            this.g = null;
            synchronized (obj) {
                aua auaVar = this.h;
                if (auaVar != null) {
                    this.d.removeCallbacks(auaVar);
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
