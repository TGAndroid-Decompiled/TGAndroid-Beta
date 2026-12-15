package defpackage;

import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public final class f59 implements hh6 {
    public final i59 E;
    public final Uri b;
    public final ybb c;
    public final w37 d;
    public final i59 e;
    public final eu2 f;
    public volatile boolean n;
    public long s;
    public fcc x;
    public boolean y;
    public final e31 h = new Object();
    public boolean r = true;
    public final long a = ch6.h.getAndIncrement();
    public ia3 w = b(0, null);

    public f59(i59 i59Var, Uri uri, ca3 ca3Var, w37 w37Var, i59 i59Var2, eu2 eu2Var) {
        this.E = i59Var;
        this.b = uri;
        this.c = new ybb(ca3Var);
        this.d = w37Var;
        this.e = i59Var2;
        this.f = eu2Var;
    }

    @Override
    public final void a() {
        u93 u93Var;
        cb4 cb4Var;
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
                    i59 i59Var = this.E;
                    i59Var.I.post(new c59(i59Var, (byte) 0));
                }
                long j2 = open;
                this.E.K = cs5.d(this.c.a.getResponseHeaders());
                ybb ybbVar = this.c;
                cs5 cs5Var = this.E.K;
                if (cs5Var != null && (i = cs5Var.f) != -1) {
                    u93Var = new as5(ybbVar, i, this);
                    fcc B = this.E.B(new h59(0, true));
                    this.x = B;
                    B.g(i59.m0);
                } else {
                    u93Var = ybbVar;
                }
                this.d.W(u93Var, this.b, this.c.a.getResponseHeaders(), j, j2, this.e);
                if (this.E.K != null && (cb4Var = (cb4) this.d.c) != null) {
                    cb4 a = cb4Var.a();
                    if (a instanceof eo7) {
                        ((eo7) a).t = true;
                    }
                }
                if (this.r) {
                    w37 w37Var = this.d;
                    long j3 = this.s;
                    cb4 cb4Var2 = (cb4) w37Var.c;
                    cb4Var2.getClass();
                    cb4Var2.d(j, j3);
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
                        w37 w37Var2 = this.d;
                        e31 e31Var = this.h;
                        cb4 cb4Var3 = (cb4) w37Var2.c;
                        cb4Var3.getClass();
                        yd3 yd3Var = (yd3) w37Var2.d;
                        yd3Var.getClass();
                        i2 = cb4Var3.b(yd3Var, e31Var);
                        long N = this.d.N();
                        if (N > this.E.s + j) {
                            this.f.d();
                            i59 i59Var2 = this.E;
                            i59Var2.I.post(i59Var2.H);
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
                sse.a(this.c);
            } finally {
                if (i2 != 1 && this.d.N() != -1) {
                    this.h.a = this.d.N();
                }
                sse.a(this.c);
            }
        }
    }

    public final ia3 b(long j, String str) {
        Map map = i59.l0;
        if (str != null && !str.startsWith("W/")) {
            kq kqVar = new kq(4);
            kqVar.x(map.entrySet());
            kqVar.w("If-Range", str);
            map = kqVar.f();
        }
        Map map2 = Collections.EMPTY_MAP;
        String str2 = this.E.r;
        Uri uri = this.b;
        m7f.l(uri, "The uri must be set.");
        return new ia3(uri, 1, null, map, j, -1L, str2, 6);
    }

    @Override
    public final void c() {
        this.n = true;
    }
}
