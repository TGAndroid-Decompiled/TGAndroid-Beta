package defpackage;

import android.os.Looper;
import java.util.Locale;
public final class dcg {
    public static final Object i = new Object();
    public final el6 a;
    public final int b;
    public final String c;
    public obg g;
    public u5g h;
    public long e = -1;
    public long f = 0;
    public final gh9 d = new gh9(Looper.getMainLooper(), (byte) 3);

    public dcg(long j, String str) {
        this.b = (int) j;
        this.c = str;
        this.a = new el6("RequestTracker", str);
    }

    public final void a(long j, obg obgVar) {
        obg obgVar2;
        long j2;
        long j3;
        long currentTimeMillis = System.currentTimeMillis();
        Object obj = i;
        synchronized (obj) {
            obgVar2 = this.g;
            j2 = this.e;
            j3 = this.f;
            this.e = j;
            this.g = obgVar;
            this.f = currentTimeMillis;
        }
        if (obgVar2 != null) {
            obgVar2.v(this.c, j2, j3, currentTimeMillis);
        }
        synchronized (obj) {
            u5g u5gVar = this.h;
            if (u5gVar != null) {
                this.d.removeCallbacks(u5gVar);
            }
            u5g u5gVar2 = new u5g(this, (byte) 3);
            this.h = u5gVar2;
            this.d.postDelayed(u5gVar2, this.b);
        }
    }

    public final void b(long j, int i2, czf czfVar) {
        synchronized (i) {
            if (c(j)) {
                Locale locale = Locale.ROOT;
                e(i2, czfVar, "request " + j + " completed");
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

    public final void e(int i2, czf czfVar, String str) {
        this.a.b(str, new Object[0]);
        Object obj = i;
        synchronized (obj) {
            if (this.g != null) {
                long currentTimeMillis = System.currentTimeMillis();
                obg obgVar = this.g;
                dvh.h(obgVar);
                obgVar.V(this.c, this.e, i2, czfVar, this.f, currentTimeMillis);
            }
            this.e = -1L;
            this.g = null;
            synchronized (obj) {
                u5g u5gVar = this.h;
                if (u5gVar != null) {
                    this.d.removeCallbacks(u5gVar);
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
