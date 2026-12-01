package defpackage;

import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public final class o09 implements td6 {
    public final r09 E;
    public final Uri b;
    public final x6b c;
    public final u07 d;
    public final r09 e;
    public final rs2 f;
    public volatile boolean n;
    public long s;
    public x6c x;
    public boolean y;
    public final h21 h = new Object();
    public boolean r = true;
    public final long a = od6.h.getAndIncrement();
    public t83 w = b(0, null);

    public o09(r09 r09Var, Uri uri, n83 n83Var, u07 u07Var, r09 r09Var2, rs2 rs2Var) {
        this.E = r09Var;
        this.b = uri;
        this.c = new x6b(n83Var);
        this.d = u07Var;
        this.e = r09Var2;
        this.f = rs2Var;
    }

    @Override
    public final void a() {
        f83 f83Var;
        k94 k94Var;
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
                    r09 r09Var = this.E;
                    r09Var.I.post(new l09(r09Var, (byte) 0));
                }
                long j2 = open;
                this.E.K = ro5.d(this.c.a.getResponseHeaders());
                x6b x6bVar = this.c;
                ro5 ro5Var = this.E.K;
                if (ro5Var != null && (i = ro5Var.f) != -1) {
                    f83Var = new po5(x6bVar, i, this);
                    x6c y = this.E.y(new q09(0, true));
                    this.x = y;
                    y.g(r09.m0);
                } else {
                    f83Var = x6bVar;
                }
                this.d.X(f83Var, this.b, this.c.a.getResponseHeaders(), j, j2, this.e);
                if (this.E.K != null && (k94Var = (k94) this.d.c) != null) {
                    k94 a = k94Var.a();
                    if (a instanceof cl7) {
                        ((cl7) a).t = true;
                    }
                }
                if (this.r) {
                    u07 u07Var = this.d;
                    long j3 = this.s;
                    k94 k94Var2 = (k94) u07Var.c;
                    k94Var2.getClass();
                    k94Var2.d(j, j3);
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
                        u07 u07Var2 = this.d;
                        h21 h21Var = this.h;
                        k94 k94Var3 = (k94) u07Var2.c;
                        k94Var3.getClass();
                        ic3 ic3Var = (ic3) u07Var2.d;
                        ic3Var.getClass();
                        i2 = k94Var3.b(ic3Var, h21Var);
                        long P = this.d.P();
                        if (P > this.E.s + j) {
                            this.f.d();
                            r09 r09Var2 = this.E;
                            r09Var2.I.post(r09Var2.H);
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
                zme.a(this.c);
            } finally {
                if (i2 != 1 && this.d.P() != -1) {
                    this.h.a = this.d.P();
                }
                zme.a(this.c);
            }
        }
    }

    public final t83 b(long j, String str) {
        Map map = r09.l0;
        if (str != null && !str.startsWith("W/")) {
            jp jpVar = new jp(4);
            jpVar.y(map.entrySet());
            jpVar.x("If-Range", str);
            map = jpVar.f();
        }
        Map map2 = Collections.EMPTY_MAP;
        String str2 = this.E.r;
        Uri uri = this.b;
        u1f.l(uri, "The uri must be set.");
        return new t83(uri, 1, null, map, j, -1L, str2, 6);
    }

    @Override
    public final void e() {
        this.n = true;
    }
}
