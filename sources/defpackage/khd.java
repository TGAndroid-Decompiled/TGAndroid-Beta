package defpackage;

import android.os.Looper;
import java.util.Locale;
public final class khd {
    public static final Object i = new Object();
    public final mf6 a;
    public final int b;
    public final String c;
    public vgd g;
    public pxa h;
    public long e = -1;
    public long f = 0;
    public final jb9 d = new jb9(Looper.getMainLooper(), (byte) 3);

    public khd(long j, String str) {
        this.b = (int) j;
        this.c = str;
        this.a = new mf6("RequestTracker", str);
    }

    public final void a(long j, vgd vgdVar) {
        vgd vgdVar2;
        long j2;
        long j3;
        long currentTimeMillis = System.currentTimeMillis();
        Object obj = i;
        synchronized (obj) {
            vgdVar2 = this.g;
            j2 = this.e;
            j3 = this.f;
            this.e = j;
            this.g = vgdVar;
            this.f = currentTimeMillis;
        }
        if (vgdVar2 != null) {
            vgdVar2.t0(this.c, j2, j3, currentTimeMillis);
        }
        synchronized (obj) {
            pxa pxaVar = this.h;
            if (pxaVar != null) {
                this.d.removeCallbacks(pxaVar);
            }
            pxa pxaVar2 = new pxa(this, (byte) 26);
            this.h = pxaVar2;
            this.d.postDelayed(pxaVar2, this.b);
        }
    }

    public final void b(long j, int i2, hgd hgdVar) {
        synchronized (i) {
            if (c(j)) {
                Locale locale = Locale.ROOT;
                e(i2, hgdVar, "request " + j + " completed");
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

    public final void e(int i2, hgd hgdVar, String str) {
        this.a.b(str, new Object[0]);
        Object obj = i;
        synchronized (obj) {
            if (this.g != null) {
                long currentTimeMillis = System.currentTimeMillis();
                vgd vgdVar = this.g;
                vye.h(vgdVar);
                vgdVar.b0(this.c, this.e, i2, hgdVar, this.f, currentTimeMillis);
            }
            this.e = -1L;
            this.g = null;
            synchronized (obj) {
                pxa pxaVar = this.h;
                if (pxaVar != null) {
                    this.d.removeCallbacks(pxaVar);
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
