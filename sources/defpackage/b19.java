package defpackage;

import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public final class b19 implements zd6 {
    public final e19 H;
    public final Uri b;
    public final w4b c;
    public final f17 d;
    public final e19 e;
    public final bs2 f;
    public volatile boolean n;
    public long s;
    public m8f x;
    public boolean y;
    public final d31 h = new Object();
    public boolean r = true;
    public final long a = ud6.h.getAndIncrement();
    public z73 w = c(0, null);

    public b19(e19 e19Var, Uri uri, t73 t73Var, f17 f17Var, e19 e19Var2, bs2 bs2Var) {
        this.H = e19Var;
        this.b = uri;
        this.c = new w4b(t73Var);
        this.d = f17Var;
        this.e = e19Var2;
        this.f = bs2Var;
    }

    @Override
    public final void a() {
        l73 l73Var;
        w94 w94Var;
        int i;
        int i2 = 0;
        String str = null;
        while (i2 == 0 && !this.n) {
            try {
                long j = this.h.a;
                z73 c = c(j, str);
                this.w = c;
                long open = this.c.open(c);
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
                    e19 e19Var = this.H;
                    e19Var.L.post(new y09(e19Var, (byte) 0));
                }
                long j2 = open;
                this.H.N = ap5.d(this.c.a.getResponseHeaders());
                w4b w4bVar = this.c;
                ap5 ap5Var = this.H.N;
                if (ap5Var != null && (i = ap5Var.f) != -1) {
                    l73Var = new yo5(w4bVar, i, this);
                    m8f z = this.H.z(new d19(0, true));
                    this.x = z;
                    z.g(e19.p0);
                } else {
                    l73Var = w4bVar;
                }
                this.d.Q(l73Var, this.b, this.c.a.getResponseHeaders(), j, j2, this.e);
                if (this.H.N != null && (w94Var = (w94) this.d.c) != null) {
                    w94 a = w94Var.a();
                    if (a instanceof bl7) {
                        ((bl7) a).t = true;
                    }
                }
                if (this.r) {
                    f17 f17Var = this.d;
                    long j3 = this.s;
                    w94 w94Var2 = (w94) f17Var.c;
                    w94Var2.getClass();
                    w94Var2.d(j, j3);
                    this.r = false;
                }
                while (i2 == 0 && !this.n) {
                    try {
                        this.f.a();
                        f17 f17Var2 = this.d;
                        d31 d31Var = this.h;
                        w94 w94Var3 = (w94) f17Var2.c;
                        w94Var3.getClass();
                        ec3 ec3Var = (ec3) f17Var2.d;
                        ec3Var.getClass();
                        i2 = w94Var3.b(ec3Var, d31Var);
                        long J = this.d.J();
                        if (J > this.H.s + j) {
                            this.f.d();
                            e19 e19Var2 = this.H;
                            e19Var2.L.post(e19Var2.K);
                            j = J;
                        }
                    } catch (InterruptedException unused) {
                        throw new InterruptedIOException();
                    }
                }
                if (i2 == 1) {
                    i2 = 0;
                } else if (this.d.J() != -1) {
                    this.h.a = this.d.J();
                }
                fsh.a(this.c);
            } finally {
                if (i2 != 1 && this.d.J() != -1) {
                    this.h.a = this.d.J();
                }
                fsh.a(this.c);
            }
        }
    }

    @Override
    public final void b() {
        this.n = true;
    }

    public final z73 c(long j, String str) {
        Map map = e19.o0;
        if (str != null && !str.startsWith("W/")) {
            yq yqVar = new yq(4, (byte) 6);
            yqVar.z(map.entrySet());
            yqVar.y("If-Range", str);
            map = yqVar.g();
        }
        Map map2 = Collections.EMPTY_MAP;
        String str2 = this.H.r;
        Uri uri = this.b;
        a7i.l(uri, "The uri must be set.");
        return new z73(uri, 1, null, map, j, -1L, str2, 6);
    }
}
