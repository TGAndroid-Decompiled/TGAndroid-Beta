package defpackage;

import android.os.Looper;
import java.util.Locale;
public final class cjd {
    public static final Object i = new Object();
    public final rg6 a;
    public final int b;
    public final String c;
    public nid g;
    public mqa h;
    public long e = -1;
    public long f = 0;
    public final qc9 d = new qc9(Looper.getMainLooper(), (byte) 3);

    public cjd(long j, String str) {
        this.b = (int) j;
        this.c = str;
        this.a = new rg6("RequestTracker", str);
    }

    public final void a(long j, nid nidVar) {
        nid nidVar2;
        long j2;
        long j3;
        long currentTimeMillis = System.currentTimeMillis();
        Object obj = i;
        synchronized (obj) {
            nidVar2 = this.g;
            j2 = this.e;
            j3 = this.f;
            this.e = j;
            this.g = nidVar;
            this.f = currentTimeMillis;
        }
        if (nidVar2 != null) {
            nidVar2.t0(this.c, j2, j3, currentTimeMillis);
        }
        synchronized (obj) {
            mqa mqaVar = this.h;
            if (mqaVar != null) {
                this.d.removeCallbacks(mqaVar);
            }
            mqa mqaVar2 = new mqa(this, (byte) 27);
            this.h = mqaVar2;
            this.d.postDelayed(mqaVar2, this.b);
        }
    }

    public final void b(long j, int i2, zhd zhdVar) {
        synchronized (i) {
            if (c(j)) {
                Locale locale = Locale.ROOT;
                e(i2, zhdVar, "request " + j + " completed");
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

    public final void e(int i2, zhd zhdVar, String str) {
        this.a.b(str, new Object[0]);
        Object obj = i;
        synchronized (obj) {
            if (this.g != null) {
                long currentTimeMillis = System.currentTimeMillis();
                nid nidVar = this.g;
                r0f.h(nidVar);
                nidVar.b0(this.c, this.e, i2, zhdVar, this.f, currentTimeMillis);
            }
            this.e = -1L;
            this.g = null;
            synchronized (obj) {
                mqa mqaVar = this.h;
                if (mqaVar != null) {
                    this.d.removeCallbacks(mqaVar);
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
