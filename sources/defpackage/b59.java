package defpackage;

import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public final class b59 implements eh6 {
    public final e59 E;
    public final Uri b;
    public final ubb c;
    public final s37 d;
    public final e59 e;
    public final eu2 f;
    public volatile boolean n;
    public long s;
    public wbc x;
    public boolean y;
    public final e31 h = new Object();
    public boolean r = true;
    public final long a = zg6.h.getAndIncrement();
    public ia3 w = b(0, null);

    public b59(e59 e59Var, Uri uri, ca3 ca3Var, s37 s37Var, e59 e59Var2, eu2 eu2Var) {
        this.E = e59Var;
        this.b = uri;
        this.c = new ubb(ca3Var);
        this.d = s37Var;
        this.e = e59Var2;
        this.f = eu2Var;
    }

    @Override
    public final void a() {
        u93 u93Var;
        za4 za4Var;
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
                    e59 e59Var = this.E;
                    e59Var.I.post(new y49(e59Var, (byte) 0));
                }
                long j2 = open;
                this.E.K = zr5.d(this.c.a.getResponseHeaders());
                ubb ubbVar = this.c;
                zr5 zr5Var = this.E.K;
                if (zr5Var != null && (i = zr5Var.f) != -1) {
                    u93Var = new xr5(ubbVar, i, this);
                    wbc B = this.E.B(new d59(0, true));
                    this.x = B;
                    B.g(e59.m0);
                } else {
                    u93Var = ubbVar;
                }
                this.d.W(u93Var, this.b, this.c.a.getResponseHeaders(), j, j2, this.e);
                if (this.E.K != null && (za4Var = (za4) this.d.c) != null) {
                    za4 a = za4Var.a();
                    if (a instanceof ao7) {
                        ((ao7) a).t = true;
                    }
                }
                if (this.r) {
                    s37 s37Var = this.d;
                    long j3 = this.s;
                    za4 za4Var2 = (za4) s37Var.c;
                    za4Var2.getClass();
                    za4Var2.d(j, j3);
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
                        s37 s37Var2 = this.d;
                        e31 e31Var = this.h;
                        za4 za4Var3 = (za4) s37Var2.c;
                        za4Var3.getClass();
                        yd3 yd3Var = (yd3) s37Var2.d;
                        yd3Var.getClass();
                        i2 = za4Var3.b(yd3Var, e31Var);
                        long N = this.d.N();
                        if (N > this.E.s + j) {
                            this.f.d();
                            e59 e59Var2 = this.E;
                            e59Var2.I.post(e59Var2.H);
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
                gse.a(this.c);
            } finally {
                if (i2 != 1 && this.d.N() != -1) {
                    this.h.a = this.d.N();
                }
                gse.a(this.c);
            }
        }
    }

    public final ia3 b(long j, String str) {
        Map map = e59.l0;
        if (str != null && !str.startsWith("W/")) {
            kq kqVar = new kq(4);
            kqVar.x(map.entrySet());
            kqVar.w("If-Range", str);
            map = kqVar.f();
        }
        Map map2 = Collections.EMPTY_MAP;
        String str2 = this.E.r;
        Uri uri = this.b;
        a7f.l(uri, "The uri must be set.");
        return new ia3(uri, 1, null, map, j, -1L, str2, 6);
    }

    @Override
    public final void c() {
        this.n = true;
    }
}
