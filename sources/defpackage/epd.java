package defpackage;

import android.os.Looper;
import java.util.Locale;
public final class epd {
    public static final Object i = new Object();
    public final zk6 a;
    public final int b;
    public final String c;
    public pod g;
    public xta h;
    public long e = -1;
    public long f = 0;
    public final xh9 d = new xh9(Looper.getMainLooper(), (byte) 3);

    public epd(long j, String str) {
        this.b = (int) j;
        this.c = str;
        this.a = new zk6("RequestTracker", str);
    }

    public final void a(long j, pod podVar) {
        pod podVar2;
        long j2;
        long j3;
        long currentTimeMillis = System.currentTimeMillis();
        Object obj = i;
        synchronized (obj) {
            podVar2 = this.g;
            j2 = this.e;
            j3 = this.f;
            this.e = j;
            this.g = podVar;
            this.f = currentTimeMillis;
        }
        if (podVar2 != null) {
            podVar2.h(this.c, j2, j3, currentTimeMillis);
        }
        synchronized (obj) {
            xta xtaVar = this.h;
            if (xtaVar != null) {
                this.d.removeCallbacks(xtaVar);
            }
            xta xtaVar2 = new xta(this, (byte) 27);
            this.h = xtaVar2;
            this.d.postDelayed(xtaVar2, this.b);
        }
    }

    public final void b(long j, int i2, bod bodVar) {
        synchronized (i) {
            if (c(j)) {
                Locale locale = Locale.ROOT;
                e(i2, bodVar, "request " + j + " completed");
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

    public final void e(int i2, bod bodVar, String str) {
        this.a.b(str, new Object[0]);
        Object obj = i;
        synchronized (obj) {
            if (this.g != null) {
                long currentTimeMillis = System.currentTimeMillis();
                pod podVar = this.g;
                z6f.h(podVar);
                podVar.g(this.c, this.e, i2, bodVar, this.f, currentTimeMillis);
            }
            this.e = -1L;
            this.g = null;
            synchronized (obj) {
                xta xtaVar = this.h;
                if (xtaVar != null) {
                    this.d.removeCallbacks(xtaVar);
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
