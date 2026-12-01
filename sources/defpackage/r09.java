package defpackage;

import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public final class r09 implements ud6 {
    public final u09 E;
    public final Uri b;
    public final a7b c;
    public final v07 d;
    public final u09 e;
    public final rs2 f;
    public volatile boolean n;
    public long s;
    public a7c x;
    public boolean y;
    public final h21 h = new Object();
    public boolean r = true;
    public final long a = pd6.h.getAndIncrement();
    public t83 w = b(0, null);

    public r09(u09 u09Var, Uri uri, n83 n83Var, v07 v07Var, u09 u09Var2, rs2 rs2Var) {
        this.E = u09Var;
        this.b = uri;
        this.c = new a7b(n83Var);
        this.d = v07Var;
        this.e = u09Var2;
        this.f = rs2Var;
    }

    @Override
    public final void a() {
        f83 f83Var;
        l94 l94Var;
        int i;
        int i2 = 0;
        String str = null;
        while (i2 == 0 && !this.n) {
            try {
                long j = this.h.a;
                t83 b = b(j, str);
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
                    u09 u09Var = this.E;
                    u09Var.I.post(new o09(u09Var, (byte) 0));
                }
                long j2 = open;
                this.E.K = so5.d(this.c.a.getResponseHeaders());
                a7b a7bVar = this.c;
                so5 so5Var = this.E.K;
                if (so5Var != null && (i = so5Var.f) != -1) {
                    f83Var = new qo5(a7bVar, i, this);
                    a7c y = this.E.y(new t09(0, true));
                    this.x = y;
                    y.g(u09.m0);
                } else {
                    f83Var = a7bVar;
                }
                this.d.X(f83Var, this.b, this.c.a.getResponseHeaders(), j, j2, this.e);
                if (this.E.K != null && (l94Var = (l94) this.d.c) != null) {
                    l94 a = l94Var.a();
                    if (a instanceof dl7) {
                        ((dl7) a).t = true;
                    }
                }
                if (this.r) {
                    v07 v07Var = this.d;
                    long j3 = this.s;
                    l94 l94Var2 = (l94) v07Var.c;
                    l94Var2.getClass();
                    l94Var2.d(j, j3);
                    this.r = false;
                }
                while (i2 == 0 && !this.n) {
                    try {
                        rs2 rs2Var = this.f;
                        synchronized (rs2Var) {
                            while (!rs2Var.b) {
                                rs2Var.a.getClass();
                                rs2Var.wait();
                            }
                        }
                        v07 v07Var2 = this.d;
                        h21 h21Var = this.h;
                        l94 l94Var3 = (l94) v07Var2.c;
                        l94Var3.getClass();
                        ic3 ic3Var = (ic3) v07Var2.d;
                        ic3Var.getClass();
                        i2 = l94Var3.b(ic3Var, h21Var);
                        long P = this.d.P();
                        if (P > this.E.s + j) {
                            this.f.d();
                            u09 u09Var2 = this.E;
                            u09Var2.I.post(u09Var2.H);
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
                cne.a(this.c);
            } finally {
                if (i2 != 1 && this.d.P() != -1) {
                    this.h.a = this.d.P();
                }
                cne.a(this.c);
            }
        }
    }

    public final t83 b(long j, String str) {
        Map map = u09.l0;
        if (str != null && !str.startsWith("W/")) {
            jp jpVar = new jp(4);
            jpVar.y(map.entrySet());
            jpVar.x("If-Range", str);
            map = jpVar.f();
        }
        Map map2 = Collections.EMPTY_MAP;
        String str2 = this.E.r;
        Uri uri = this.b;
        x1f.l(uri, "The uri must be set.");
        return new t83(uri, 1, null, map, j, -1L, str2, 6);
    }

    @Override
    public final void e() {
        this.n = true;
    }
}
