package defpackage;

import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public final class j19 implements oe6 {
    public final m19 E;
    public final Uri b;
    public final u7b c;
    public final o17 d;
    public final m19 e;
    public final jt2 f;
    public volatile boolean n;
    public long s;
    public v7c x;
    public boolean y;
    public final t21 h = new Object();
    public boolean r = true;
    public final long a = je6.h.getAndIncrement();
    public m93 w = b(0, null);

    public j19(m19 m19Var, Uri uri, g93 g93Var, o17 o17Var, m19 m19Var2, jt2 jt2Var) {
        this.E = m19Var;
        this.b = uri;
        this.c = new u7b(g93Var);
        this.d = o17Var;
        this.e = m19Var2;
        this.f = jt2Var;
    }

    @Override
    public final void a() {
        y83 y83Var;
        fa4 fa4Var;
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
                    m19 m19Var = this.E;
                    m19Var.I.post(new g19(m19Var, (byte) 0));
                }
                long j2 = open;
                this.E.K = mp5.d(this.c.a.getResponseHeaders());
                u7b u7bVar = this.c;
                mp5 mp5Var = this.E.K;
                if (mp5Var != null && (i = mp5Var.f) != -1) {
                    y83Var = new kp5(u7bVar, i, this);
                    v7c y = this.E.y(new l19(0, true));
                    this.x = y;
                    y.g(m19.m0);
                } else {
                    y83Var = u7bVar;
                }
                this.d.X(y83Var, this.b, this.c.a.getResponseHeaders(), j, j2, this.e);
                if (this.E.K != null && (fa4Var = (fa4) this.d.c) != null) {
                    fa4 a = fa4Var.a();
                    if (a instanceof tl7) {
                        ((tl7) a).t = true;
                    }
                }
                if (this.r) {
                    o17 o17Var = this.d;
                    long j3 = this.s;
                    fa4 fa4Var2 = (fa4) o17Var.c;
                    fa4Var2.getClass();
                    fa4Var2.d(j, j3);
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
                        o17 o17Var2 = this.d;
                        t21 t21Var = this.h;
                        fa4 fa4Var3 = (fa4) o17Var2.c;
                        fa4Var3.getClass();
                        bd3 bd3Var = (bd3) o17Var2.d;
                        bd3Var.getClass();
                        i2 = fa4Var3.b(bd3Var, t21Var);
                        long O = this.d.O();
                        if (O > this.E.s + j) {
                            this.f.d();
                            m19 m19Var2 = this.E;
                            m19Var2.I.post(m19Var2.H);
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
                coe.a(this.c);
            } finally {
                if (i2 != 1 && this.d.O() != -1) {
                    this.h.a = this.d.O();
                }
                coe.a(this.c);
            }
        }
    }

    public final m93 b(long j, String str) {
        Map map = m19.l0;
        if (str != null && !str.startsWith("W/")) {
            wp wpVar = new wp(4);
            wpVar.y(map.entrySet());
            wpVar.x("If-Range", str);
            map = wpVar.f();
        }
        Map map2 = Collections.EMPTY_MAP;
        String str2 = this.E.r;
        Uri uri = this.b;
        w2f.l(uri, "The uri must be set.");
        return new m93(uri, 1, null, map, j, -1L, str2, 6);
    }

    @Override
    public final void e() {
        this.n = true;
    }
}
