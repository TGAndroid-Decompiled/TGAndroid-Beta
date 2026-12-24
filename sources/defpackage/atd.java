package defpackage;

import android.os.Looper;
import java.util.Locale;
public final class atd {
    public static final Object i = new Object();
    public final ql6 a;
    public final int b;
    public final String c;
    public lsd g;
    public uva h;
    public long e = -1;
    public long f = 0;
    public final yj9 d = new yj9(Looper.getMainLooper(), (byte) 3);

    public atd(long j, String str) {
        this.b = (int) j;
        this.c = str;
        this.a = new ql6("RequestTracker", str);
    }

    public final void a(long j, lsd lsdVar) {
        lsd lsdVar2;
        long j2;
        long j3;
        long currentTimeMillis = System.currentTimeMillis();
        Object obj = i;
        synchronized (obj) {
            lsdVar2 = this.g;
            j2 = this.e;
            j3 = this.f;
            this.e = j;
            this.g = lsdVar;
            this.f = currentTimeMillis;
        }
        if (lsdVar2 != null) {
            lsdVar2.l(this.c, j2, j3, currentTimeMillis);
        }
        synchronized (obj) {
            uva uvaVar = this.h;
            if (uvaVar != null) {
                this.d.removeCallbacks(uvaVar);
            }
            uva uvaVar2 = new uva(this, (byte) 29);
            this.h = uvaVar2;
            this.d.postDelayed(uvaVar2, this.b);
        }
    }

    public final void b(long j, int i2, wrd wrdVar) {
        synchronized (i) {
            if (c(j)) {
                Locale locale = Locale.ROOT;
                e(i2, wrdVar, "request " + j + " completed");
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

    public final void e(int i2, wrd wrdVar, String str) {
        this.a.b(str, new Object[0]);
        Object obj = i;
        synchronized (obj) {
            if (this.g != null) {
                long currentTimeMillis = System.currentTimeMillis();
                lsd lsdVar = this.g;
                saf.h(lsdVar);
                lsdVar.g(this.c, this.e, i2, wrdVar, this.f, currentTimeMillis);
            }
            this.e = -1L;
            this.g = null;
            synchronized (obj) {
                uva uvaVar = this.h;
                if (uvaVar != null) {
                    this.d.removeCallbacks(uvaVar);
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
