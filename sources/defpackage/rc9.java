package defpackage;

import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public final class rc9 implements tn6 {
    public final uc9 H;
    public final Uri b;
    public final rkb c;
    public final ma7 d;
    public final uc9 e;
    public final lw2 f;
    public volatile boolean n;
    public long s;
    public llc x;
    public boolean y;
    public final u41 h = new Object();
    public boolean r = true;
    public final long a = on6.h.getAndIncrement();
    public qc3 w = b(0, null);

    public rc9(uc9 uc9Var, Uri uri, kc3 kc3Var, ma7 ma7Var, uc9 uc9Var2, lw2 lw2Var) {
        this.H = uc9Var;
        this.b = uri;
        this.c = new rkb(kc3Var);
        this.d = ma7Var;
        this.e = uc9Var2;
        this.f = lw2Var;
    }

    @Override
    public final void a() {
        cc3 cc3Var;
        rf4 rf4Var;
        int i;
        int i2 = 0;
        String str = null;
        while (i2 == 0 && !this.n) {
            try {
                long j = this.h.a;
                qc3 b = b(j, str);
                this.w = b;
                long open = this.c.open(b);
                if (this.n) {
                    return;
                }
                List list = (List) this.c.a.getResponseHeaders().get("ETag");
                if (list != null && !list.isEmpty()) {
                    str = (String) list.get(0);
                } else {
                    str = null;
                }
                if (open != -1) {
                    open += j;
                    uc9 uc9Var = this.H;
                    uc9Var.L.post(new oc9(uc9Var, (byte) 0));
                }
                long j2 = open;
                this.H.N = zx5.d(this.c.a.getResponseHeaders());
                rkb rkbVar = this.c;
                zx5 zx5Var = this.H.N;
                if (zx5Var != null && (i = zx5Var.f) != -1) {
                    cc3Var = new xx5(rkbVar, i, this);
                    llc A = this.H.A(new tc9(0, true));
                    this.x = A;
                    A.g(uc9.p0);
                } else {
                    cc3Var = rkbVar;
                }
                this.d.b0(cc3Var, this.b, this.c.a.getResponseHeaders(), j, j2, this.e);
                if (this.H.N != null && (rf4Var = (rf4) this.d.c) != null) {
                    rf4 a = rf4Var.a();
                    if (a instanceof vu7) {
                        ((vu7) a).t = true;
                    }
                }
                if (this.r) {
                    ma7 ma7Var = this.d;
                    long j3 = this.s;
                    rf4 rf4Var2 = (rf4) ma7Var.c;
                    rf4Var2.getClass();
                    rf4Var2.d(j, j3);
                    this.r = false;
                }
                while (i2 == 0 && !this.n) {
                    try {
                        this.f.a();
                        ma7 ma7Var2 = this.d;
                        u41 u41Var = this.h;
                        rf4 rf4Var3 = (rf4) ma7Var2.c;
                        rf4Var3.getClass();
                        vg3 vg3Var = (vg3) ma7Var2.d;
                        vg3Var.getClass();
                        i2 = rf4Var3.b(vg3Var, u41Var);
                        long S = this.d.S();
                        if (S > this.H.s + j) {
                            this.f.d();
                            uc9 uc9Var2 = this.H;
                            uc9Var2.L.post(uc9Var2.K);
                            j = S;
                        }
                    } catch (InterruptedException unused) {
                        throw new InterruptedIOException();
                    }
                }
                if (i2 == 1) {
                    i2 = 0;
                } else if (this.d.S() != -1) {
                    this.h.a = this.d.S();
                }
                w4f.a(this.c);
            } finally {
                if (i2 != 1 && this.d.S() != -1) {
                    this.h.a = this.d.S();
                }
                w4f.a(this.c);
            }
        }
    }

    public final qc3 b(long j, String str) {
        Map map = uc9.o0;
        if (str != null && !str.startsWith("W/")) {
            lr lrVar = new lr(4);
            lrVar.y(map.entrySet());
            lrVar.x("If-Range", str);
            map = lrVar.f();
        }
        Map map2 = Collections.EMPTY_MAP;
        String str2 = this.H.r;
        Uri uri = this.b;
        tjf.l(uri, "The uri must be set.");
        return new qc3(uri, 1, null, map, j, -1L, str2, 6);
    }

    @Override
    public final void i() {
        this.n = true;
    }
}
