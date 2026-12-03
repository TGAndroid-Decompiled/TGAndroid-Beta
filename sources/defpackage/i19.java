package defpackage;

import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public final class i19 implements ne6 {
    public final l19 E;
    public final Uri b;
    public final t7b c;
    public final n17 d;
    public final l19 e;
    public final jt2 f;
    public volatile boolean n;
    public long s;
    public u7c x;
    public boolean y;
    public final t21 h = new Object();
    public boolean r = true;
    public final long a = ie6.h.getAndIncrement();
    public m93 w = b(0, null);

    public i19(l19 l19Var, Uri uri, g93 g93Var, n17 n17Var, l19 l19Var2, jt2 jt2Var) {
        this.E = l19Var;
        this.b = uri;
        this.c = new t7b(g93Var);
        this.d = n17Var;
        this.e = l19Var2;
        this.f = jt2Var;
    }

    @Override
    public final void a() {
        y83 y83Var;
        ea4 ea4Var;
        int i;
        int i2 = 0;
        String str = null;
        while (i2 == 0 && !this.n) {
            try {
                long j = this.h.a;
                m93 b = b(j, str);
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
                    l19 l19Var = this.E;
                    l19Var.I.post(new f19(l19Var, (byte) 0));
                }
                long j2 = open;
                this.E.K = lp5.d(this.c.a.getResponseHeaders());
                t7b t7bVar = this.c;
                lp5 lp5Var = this.E.K;
                if (lp5Var != null && (i = lp5Var.f) != -1) {
                    y83Var = new jp5(t7bVar, i, this);
                    u7c y = this.E.y(new k19(0, true));
                    this.x = y;
                    y.g(l19.m0);
                } else {
                    y83Var = t7bVar;
                }
                this.d.X(y83Var, this.b, this.c.a.getResponseHeaders(), j, j2, this.e);
                if (this.E.K != null && (ea4Var = (ea4) this.d.c) != null) {
                    ea4 a = ea4Var.a();
                    if (a instanceof sl7) {
                        ((sl7) a).t = true;
                    }
                }
                if (this.r) {
                    n17 n17Var = this.d;
                    long j3 = this.s;
                    ea4 ea4Var2 = (ea4) n17Var.c;
                    ea4Var2.getClass();
                    ea4Var2.d(j, j3);
                    this.r = false;
                }
                while (i2 == 0 && !this.n) {
                    try {
                        jt2 jt2Var = this.f;
                        synchronized (jt2Var) {
                            while (!jt2Var.b) {
                                jt2Var.a.getClass();
                                jt2Var.wait();
                            }
                        }
                        n17 n17Var2 = this.d;
                        t21 t21Var = this.h;
                        ea4 ea4Var3 = (ea4) n17Var2.c;
                        ea4Var3.getClass();
                        bd3 bd3Var = (bd3) n17Var2.d;
                        bd3Var.getClass();
                        i2 = ea4Var3.b(bd3Var, t21Var);
                        long O = this.d.O();
                        if (O > this.E.s + j) {
                            this.f.d();
                            l19 l19Var2 = this.E;
                            l19Var2.I.post(l19Var2.H);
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
                boe.a(this.c);
            } finally {
                if (i2 != 1 && this.d.O() != -1) {
                    this.h.a = this.d.O();
                }
                boe.a(this.c);
            }
        }
    }

    public final m93 b(long j, String str) {
        Map map = l19.l0;
        if (str != null && !str.startsWith("W/")) {
            wp wpVar = new wp(4);
            wpVar.y(map.entrySet());
            wpVar.x("If-Range", str);
            map = wpVar.f();
        }
        Map map2 = Collections.EMPTY_MAP;
        String str2 = this.E.r;
        Uri uri = this.b;
        v2f.l(uri, "The uri must be set.");
        return new m93(uri, 1, null, map, j, -1L, str2, 6);
    }

    @Override
    public final void e() {
        this.n = true;
    }
}
