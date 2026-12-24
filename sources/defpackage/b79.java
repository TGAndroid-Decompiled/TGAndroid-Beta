package defpackage;

import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public final class b79 implements vh6 {
    public final e79 E;
    public final Uri b;
    public final udb c;
    public final b57 d;
    public final e79 e;
    public final cu2 f;
    public volatile boolean n;
    public long s;
    public wec x;
    public boolean y;
    public final b31 h = new Object();
    public boolean r = true;
    public final long a = qh6.h.getAndIncrement();
    public da3 w = b(0, null);

    public b79(e79 e79Var, Uri uri, x93 x93Var, b57 b57Var, e79 e79Var2, cu2 cu2Var) {
        this.E = e79Var;
        this.b = uri;
        this.c = new udb(x93Var);
        this.d = b57Var;
        this.e = e79Var2;
        this.f = cu2Var;
    }

    @Override
    public final void a() {
        p93 p93Var;
        za4 za4Var;
        int i;
        int i2 = 0;
        String str = null;
        while (i2 == 0 && !this.n) {
            try {
                long j = this.h.a;
                da3 b = b(j, str);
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
                    e79 e79Var = this.E;
                    e79Var.I.post(new y69(e79Var, (byte) 0));
                }
                long j2 = open;
                this.E.K = ps5.d(this.c.a.getResponseHeaders());
                udb udbVar = this.c;
                ps5 ps5Var = this.E.K;
                if (ps5Var != null && (i = ps5Var.f) != -1) {
                    p93Var = new ns5(udbVar, i, this);
                    wec A = this.E.A(new d79(0, true));
                    this.x = A;
                    A.g(e79.m0);
                } else {
                    p93Var = udbVar;
                }
                this.d.Y(p93Var, this.b, this.c.a.getResponseHeaders(), j, j2, this.e);
                if (this.E.K != null && (za4Var = (za4) this.d.c) != null) {
                    za4 a = za4Var.a();
                    if (a instanceof ip7) {
                        ((ip7) a).t = true;
                    }
                }
                if (this.r) {
                    b57 b57Var = this.d;
                    long j3 = this.s;
                    za4 za4Var2 = (za4) b57Var.c;
                    za4Var2.getClass();
                    za4Var2.d(j, j3);
                    this.r = false;
                }
                while (i2 == 0 && !this.n) {
                    try {
                        cu2 cu2Var = this.f;
                        synchronized (cu2Var) {
                            while (!cu2Var.b) {
                                cu2Var.a.getClass();
                                cu2Var.wait();
                            }
                        }
                        b57 b57Var2 = this.d;
                        b31 b31Var = this.h;
                        za4 za4Var3 = (za4) b57Var2.c;
                        za4Var3.getClass();
                        sd3 sd3Var = (sd3) b57Var2.d;
                        sd3Var.getClass();
                        i2 = za4Var3.b(sd3Var, b31Var);
                        long O = this.d.O();
                        if (O > this.E.s + j) {
                            this.f.d();
                            e79 e79Var2 = this.E;
                            e79Var2.I.post(e79Var2.H);
                            j = O;
                        }
                    } catch (InterruptedException unused) {
                        throw new InterruptedIOException();
                    }
                }
                if (i2 == 1) {
                    i2 = 0;
                } else if (this.d.O() != -1) {
                    this.h.a = this.d.O();
                }
                pve.a(this.c);
            } finally {
                if (i2 != 1 && this.d.O() != -1) {
                    this.h.a = this.d.O();
                }
                pve.a(this.c);
            }
        }
    }

    public final da3 b(long j, String str) {
        Map map = e79.l0;
        if (str != null && !str.startsWith("W/")) {
            kq kqVar = new kq(4);
            kqVar.y(map.entrySet());
            kqVar.x("If-Range", str);
            map = kqVar.e();
        }
        Map map2 = Collections.EMPTY_MAP;
        String str2 = this.E.r;
        Uri uri = this.b;
        vaf.l(uri, "The uri must be set.");
        return new da3(uri, 1, null, map, j, -1L, str2, 6);
    }

    @Override
    public final void c() {
        this.n = true;
    }
}
