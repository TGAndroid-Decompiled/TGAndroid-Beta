package defpackage;

import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public final class j19 implements pe6 {
    public final m19 E;
    public final Uri b;
    public final u7b c;
    public final p17 d;
    public final m19 e;
    public final kt2 f;
    public volatile boolean n;
    public long s;
    public v7c x;
    public boolean y;
    public final u21 h = new Object();
    public boolean r = true;
    public final long a = ke6.h.getAndIncrement();
    public n93 w = b(0, null);

    public j19(m19 m19Var, Uri uri, h93 h93Var, p17 p17Var, m19 m19Var2, kt2 kt2Var) {
        this.E = m19Var;
        this.b = uri;
        this.c = new u7b(h93Var);
        this.d = p17Var;
        this.e = m19Var2;
        this.f = kt2Var;
    }

    @Override
    public final void a() {
        z83 z83Var;
        fa4 fa4Var;
        int i;
        int i2 = 0;
        String str = null;
        while (i2 == 0 && !this.n) {
            try {
                long j = this.h.a;
                n93 b = b(j, str);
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
                this.E.K = np5.d(this.c.a.getResponseHeaders());
                u7b u7bVar = this.c;
                np5 np5Var = this.E.K;
                if (np5Var != null && (i = np5Var.f) != -1) {
                    z83Var = new lp5(u7bVar, i, this);
                    v7c y = this.E.y(new l19(0, true));
                    this.x = y;
                    y.g(m19.m0);
                } else {
                    z83Var = u7bVar;
                }
                this.d.X(z83Var, this.b, this.c.a.getResponseHeaders(), j, j2, this.e);
                if (this.E.K != null && (fa4Var = (fa4) this.d.c) != null) {
                    fa4 a = fa4Var.a();
                    if (a instanceof tl7) {
                        ((tl7) a).t = true;
                    }
                }
                if (this.r) {
                    p17 p17Var = this.d;
                    long j3 = this.s;
                    fa4 fa4Var2 = (fa4) p17Var.c;
                    fa4Var2.getClass();
                    fa4Var2.d(j, j3);
                    this.r = false;
                }
                while (i2 == 0 && !this.n) {
                    try {
                        kt2 kt2Var = this.f;
                        synchronized (kt2Var) {
                            while (!kt2Var.b) {
                                kt2Var.a.getClass();
                                kt2Var.wait();
                            }
                        }
                        p17 p17Var2 = this.d;
                        u21 u21Var = this.h;
                        fa4 fa4Var3 = (fa4) p17Var2.c;
                        fa4Var3.getClass();
                        cd3 cd3Var = (cd3) p17Var2.d;
                        cd3Var.getClass();
                        i2 = fa4Var3.b(cd3Var, u21Var);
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
                boe.a(this.c);
            } finally {
                if (i2 != 1 && this.d.O() != -1) {
                    this.h.a = this.d.O();
                }
                boe.a(this.c);
            }
        }
    }

    public final n93 b(long j, String str) {
        Map map = m19.l0;
        if (str != null && !str.startsWith("W/")) {
            xp xpVar = new xp(4);
            xpVar.y(map.entrySet());
            xpVar.x("If-Range", str);
            map = xpVar.f();
        }
        Map map2 = Collections.EMPTY_MAP;
        String str2 = this.E.r;
        Uri uri = this.b;
        v2f.l(uri, "The uri must be set.");
        return new n93(uri, 1, null, map, j, -1L, str2, 6);
    }

    @Override
    public final void e() {
        this.n = true;
    }
}
