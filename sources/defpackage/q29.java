package defpackage;

import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public final class q29 implements ze6 {
    public final t29 E;
    public final Uri b;
    public final h9b c;
    public final z17 d;
    public final t29 e;
    public final kt2 f;
    public volatile boolean n;
    public long s;
    public j9c x;
    public boolean y;
    public final u21 h = new Object();
    public boolean r = true;
    public final long a = ue6.h.getAndIncrement();
    public m93 w = b(0, null);

    public q29(t29 t29Var, Uri uri, g93 g93Var, z17 z17Var, t29 t29Var2, kt2 kt2Var) {
        this.E = t29Var;
        this.b = uri;
        this.c = new h9b(g93Var);
        this.d = z17Var;
        this.e = t29Var2;
        this.f = kt2Var;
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
                    t29 t29Var = this.E;
                    t29Var.I.post(new n29(t29Var, (byte) 0));
                }
                long j2 = open;
                this.E.K = up5.d(this.c.a.getResponseHeaders());
                h9b h9bVar = this.c;
                up5 up5Var = this.E.K;
                if (up5Var != null && (i = up5Var.f) != -1) {
                    y83Var = new sp5(h9bVar, i, this);
                    j9c y = this.E.y(new s29(0, true));
                    this.x = y;
                    y.g(t29.m0);
                } else {
                    y83Var = h9bVar;
                }
                this.d.X(y83Var, this.b, this.c.a.getResponseHeaders(), j, j2, this.e);
                if (this.E.K != null && (ea4Var = (ea4) this.d.c) != null) {
                    ea4 a = ea4Var.a();
                    if (a instanceof em7) {
                        ((em7) a).t = true;
                    }
                }
                if (this.r) {
                    z17 z17Var = this.d;
                    long j3 = this.s;
                    ea4 ea4Var2 = (ea4) z17Var.c;
                    ea4Var2.getClass();
                    ea4Var2.d(j, j3);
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
                        z17 z17Var2 = this.d;
                        u21 u21Var = this.h;
                        ea4 ea4Var3 = (ea4) z17Var2.c;
                        ea4Var3.getClass();
                        bd3 bd3Var = (bd3) z17Var2.d;
                        bd3Var.getClass();
                        i2 = ea4Var3.b(bd3Var, u21Var);
                        long P = this.d.P();
                        if (P > this.E.s + j) {
                            this.f.d();
                            t29 t29Var2 = this.E;
                            t29Var2.I.post(t29Var2.H);
                            j = P;
                        }
                    } catch (InterruptedException unused) {
                        throw new InterruptedIOException();
                    }
                }
                if (i2 == 1) {
                    i2 = 0;
                } else if (this.d.P() != -1) {
                    this.h.a = this.d.P();
                }
                rpe.a(this.c);
            } finally {
                if (i2 != 1 && this.d.P() != -1) {
                    this.h.a = this.d.P();
                }
                rpe.a(this.c);
            }
        }
    }

    public final m93 b(long j, String str) {
        Map map = t29.l0;
        if (str != null && !str.startsWith("W/")) {
            xp xpVar = new xp(4);
            xpVar.y(map.entrySet());
            xpVar.x("If-Range", str);
            map = xpVar.f();
        }
        Map map2 = Collections.EMPTY_MAP;
        String str2 = this.E.r;
        Uri uri = this.b;
        q4f.l(uri, "The uri must be set.");
        return new m93(uri, 1, null, map, j, -1L, str2, 6);
    }

    @Override
    public final void e() {
        this.n = true;
    }
}
