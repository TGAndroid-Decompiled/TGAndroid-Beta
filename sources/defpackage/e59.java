package defpackage;

import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public final class e59 implements gh6 {
    public final h59 E;
    public final Uri b;
    public final xbb c;
    public final v37 d;
    public final h59 e;
    public final eu2 f;
    public volatile boolean n;
    public long s;
    public dcc x;
    public boolean y;
    public final e31 h = new Object();
    public boolean r = true;
    public final long a = bh6.h.getAndIncrement();
    public ia3 w = b(0, null);

    public e59(h59 h59Var, Uri uri, ca3 ca3Var, v37 v37Var, h59 h59Var2, eu2 eu2Var) {
        this.E = h59Var;
        this.b = uri;
        this.c = new xbb(ca3Var);
        this.d = v37Var;
        this.e = h59Var2;
        this.f = eu2Var;
    }

    @Override
    public final void a() {
        u93 u93Var;
        bb4 bb4Var;
        int i;
        int i2 = 0;
        String str = null;
        while (i2 == 0 && !this.n) {
            try {
                long j = this.h.a;
                ia3 b = b(j, str);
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
                    h59 h59Var = this.E;
                    h59Var.I.post(new b59(h59Var, (byte) 0));
                }
                long j2 = open;
                this.E.K = bs5.d(this.c.a.getResponseHeaders());
                xbb xbbVar = this.c;
                bs5 bs5Var = this.E.K;
                if (bs5Var != null && (i = bs5Var.f) != -1) {
                    u93Var = new zr5(xbbVar, i, this);
                    dcc B = this.E.B(new g59(0, true));
                    this.x = B;
                    B.g(h59.m0);
                } else {
                    u93Var = xbbVar;
                }
                this.d.W(u93Var, this.b, this.c.a.getResponseHeaders(), j, j2, this.e);
                if (this.E.K != null && (bb4Var = (bb4) this.d.c) != null) {
                    bb4 a = bb4Var.a();
                    if (a instanceof do7) {
                        ((do7) a).t = true;
                    }
                }
                if (this.r) {
                    v37 v37Var = this.d;
                    long j3 = this.s;
                    bb4 bb4Var2 = (bb4) v37Var.c;
                    bb4Var2.getClass();
                    bb4Var2.d(j, j3);
                    this.r = false;
                }
                while (i2 == 0 && !this.n) {
                    try {
                        eu2 eu2Var = this.f;
                        synchronized (eu2Var) {
                            while (!eu2Var.b) {
                                eu2Var.a.getClass();
                                eu2Var.wait();
                            }
                        }
                        v37 v37Var2 = this.d;
                        e31 e31Var = this.h;
                        bb4 bb4Var3 = (bb4) v37Var2.c;
                        bb4Var3.getClass();
                        yd3 yd3Var = (yd3) v37Var2.d;
                        yd3Var.getClass();
                        i2 = bb4Var3.b(yd3Var, e31Var);
                        long N = this.d.N();
                        if (N > this.E.s + j) {
                            this.f.d();
                            h59 h59Var2 = this.E;
                            h59Var2.I.post(h59Var2.H);
                            j = N;
                        }
                    } catch (InterruptedException unused) {
                        throw new InterruptedIOException();
                    }
                }
                if (i2 == 1) {
                    i2 = 0;
                } else if (this.d.N() != -1) {
                    this.h.a = this.d.N();
                }
                qse.a(this.c);
            } finally {
                if (i2 != 1 && this.d.N() != -1) {
                    this.h.a = this.d.N();
                }
                qse.a(this.c);
            }
        }
    }

    public final ia3 b(long j, String str) {
        Map map = h59.l0;
        if (str != null && !str.startsWith("W/")) {
            kq kqVar = new kq(4);
            kqVar.x(map.entrySet());
            kqVar.w("If-Range", str);
            map = kqVar.f();
        }
        Map map2 = Collections.EMPTY_MAP;
        String str2 = this.E.r;
        Uri uri = this.b;
        k7f.l(uri, "The uri must be set.");
        return new ia3(uri, 1, null, map, j, -1L, str2, 6);
    }

    @Override
    public final void c() {
        this.n = true;
    }
}
