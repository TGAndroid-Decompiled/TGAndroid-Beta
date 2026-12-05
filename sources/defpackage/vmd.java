package defpackage;

import android.os.Looper;
import java.util.Locale;
public final class vmd {
    public static final Object i = new Object();
    public final ui6 a;
    public final int b;
    public final String c;
    public gmd g;
    public wqa h;
    public long e = -1;
    public long f = 0;
    public final qf9 d = new qf9(Looper.getMainLooper(), (byte) 3);

    public vmd(long j, String str) {
        this.b = (int) j;
        this.c = str;
        this.a = new ui6("RequestTracker", str);
    }

    public final void a(long j, gmd gmdVar) {
        gmd gmdVar2;
        long j2;
        long j3;
        long currentTimeMillis = System.currentTimeMillis();
        Object obj = i;
        synchronized (obj) {
            gmdVar2 = this.g;
            j2 = this.e;
            j3 = this.f;
            this.e = j;
            this.g = gmdVar;
            this.f = currentTimeMillis;
        }
        if (gmdVar2 != null) {
            gmdVar2.i(this.c, j2, j3, currentTimeMillis);
        }
        synchronized (obj) {
            wqa wqaVar = this.h;
            if (wqaVar != null) {
                this.d.removeCallbacks(wqaVar);
            }
            wqa wqaVar2 = new wqa(this, (byte) 29);
            this.h = wqaVar2;
            this.d.postDelayed(wqaVar2, this.b);
        }
    }

    public final void b(long j, int i2, rld rldVar) {
        synchronized (i) {
            if (c(j)) {
                Locale locale = Locale.ROOT;
                e(i2, rldVar, "request " + j + " completed");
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

    public final void e(int i2, rld rldVar, String str) {
        this.a.b(str, new Object[0]);
        Object obj = i;
        synchronized (obj) {
            if (this.g != null) {
                long currentTimeMillis = System.currentTimeMillis();
                gmd gmdVar = this.g;
                n4f.h(gmdVar);
                gmdVar.f(this.c, this.e, i2, rldVar, this.f, currentTimeMillis);
            }
            this.e = -1L;
            this.g = null;
            synchronized (obj) {
                wqa wqaVar = this.h;
                if (wqaVar != null) {
                    this.d.removeCallbacks(wqaVar);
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
