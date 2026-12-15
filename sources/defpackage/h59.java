package defpackage;

import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public final class h59 implements jh6 {
    public final k59 E;
    public final Uri b;
    public final acb c;
    public final y37 d;
    public final k59 e;
    public final eu2 f;
    public volatile boolean n;
    public long s;
    public hcc x;
    public boolean y;
    public final e31 h = new Object();
    public boolean r = true;
    public final long a = eh6.h.getAndIncrement();
    public ia3 w = b(0, null);

    public h59(k59 k59Var, Uri uri, ca3 ca3Var, y37 y37Var, k59 k59Var2, eu2 eu2Var) {
        this.E = k59Var;
        this.b = uri;
        this.c = new acb(ca3Var);
        this.d = y37Var;
        this.e = k59Var2;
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
                    k59 k59Var = this.E;
                    k59Var.I.post(new e59(k59Var, (byte) 0));
                }
                long j2 = open;
                this.E.K = es5.d(this.c.a.getResponseHeaders());
                acb acbVar = this.c;
                es5 es5Var = this.E.K;
                if (es5Var != null && (i = es5Var.f) != -1) {
                    u93Var = new cs5(acbVar, i, this);
                    hcc B = this.E.B(new j59(0, true));
                    this.x = B;
                    B.g(k59.m0);
                } else {
                    u93Var = acbVar;
                }
                this.d.W(u93Var, this.b, this.c.a.getResponseHeaders(), j, j2, this.e);
                if (this.E.K != null && (cb4Var = (cb4) this.d.c) != null) {
                    cb4 a = cb4Var.a();
                    if (a instanceof go7) {
                        ((go7) a).t = true;
                    }
                }
                if (this.r) {
                    y37 y37Var = this.d;
                    long j3 = this.s;
                    cb4 cb4Var2 = (cb4) y37Var.c;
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
                        y37 y37Var2 = this.d;
                        e31 e31Var = this.h;
                        cb4 cb4Var3 = (cb4) y37Var2.c;
                        cb4Var3.getClass();
                        yd3 yd3Var = (yd3) y37Var2.d;
                        yd3Var.getClass();
                        i2 = cb4Var3.b(yd3Var, e31Var);
                        long N = this.d.N();
                        if (N > this.E.s + j) {
                            this.f.d();
                            k59 k59Var2 = this.E;
                            k59Var2.I.post(k59Var2.H);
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
                use.a(this.c);
            } finally {
                if (i2 != 1 && this.d.N() != -1) {
                    this.h.a = this.d.N();
                }
                use.a(this.c);
            }
        }
    }

    public final ia3 b(long j, String str) {
        Map map = k59.l0;
        if (str != null && !str.startsWith("W/")) {
            kq kqVar = new kq(4);
            kqVar.x(map.entrySet());
            kqVar.w("If-Range", str);
            map = kqVar.f();
        }
        Map map2 = Collections.EMPTY_MAP;
        String str2 = this.E.r;
        Uri uri = this.b;
        o7f.l(uri, "The uri must be set.");
        return new ia3(uri, 1, null, map, j, -1L, str2, 6);
    }

    @Override
    public final void c() {
        this.n = true;
    }
}
