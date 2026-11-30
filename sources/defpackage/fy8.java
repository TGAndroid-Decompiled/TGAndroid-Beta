package defpackage;

import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public final class fy8 implements sb6 {
    public final iy8 E;
    public final Uri b;
    public final p4b c;
    public final vy6 d;
    public final iy8 e;
    public final xr2 f;
    public volatile boolean n;
    public long s;
    public o4c x;
    public boolean y;
    public final w11 h = new Object();
    public boolean r = true;
    public final long a = nb6.h.getAndIncrement();
    public w73 w = b(0, null);

    public fy8(iy8 iy8Var, Uri uri, q73 q73Var, vy6 vy6Var, iy8 iy8Var2, xr2 xr2Var) {
        this.E = iy8Var;
        this.b = uri;
        this.c = new p4b(q73Var);
        this.d = vy6Var;
        this.e = iy8Var2;
        this.f = xr2Var;
    }

    @Override
    public final void a() {
        i73 i73Var;
        n84 n84Var;
        int i;
        int i2 = 0;
        String str = null;
        while (i2 == 0 && !this.n) {
            try {
                long j = this.h.a;
                w73 b = b(j, str);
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
                    iy8 iy8Var = this.E;
                    iy8Var.I.post(new cy8(iy8Var, (byte) 0));
                }
                long j2 = open;
                this.E.K = qm5.d(this.c.a.getResponseHeaders());
                p4b p4bVar = this.c;
                qm5 qm5Var = this.E.K;
                if (qm5Var != null && (i = qm5Var.f) != -1) {
                    i73Var = new om5(p4bVar, i, this);
                    o4c y = this.E.y(new hy8(0, true));
                    this.x = y;
                    y.g(iy8.m0);
                } else {
                    i73Var = p4bVar;
                }
                this.d.X(i73Var, this.b, this.c.a.getResponseHeaders(), j, j2, this.e);
                if (this.E.K != null && (n84Var = (n84) this.d.c) != null) {
                    n84 a = n84Var.a();
                    if (a instanceof aj7) {
                        ((aj7) a).t = true;
                    }
                }
                if (this.r) {
                    vy6 vy6Var = this.d;
                    long j3 = this.s;
                    n84 n84Var2 = (n84) vy6Var.c;
                    n84Var2.getClass();
                    n84Var2.d(j, j3);
                    this.r = false;
                }
                while (i2 == 0 && !this.n) {
                    try {
                        xr2 xr2Var = this.f;
                        synchronized (xr2Var) {
                            while (!xr2Var.b) {
                                xr2Var.a.getClass();
                                xr2Var.wait();
                            }
                        }
                        vy6 vy6Var2 = this.d;
                        w11 w11Var = this.h;
                        n84 n84Var3 = (n84) vy6Var2.c;
                        n84Var3.getClass();
                        lb3 lb3Var = (lb3) vy6Var2.d;
                        lb3Var.getClass();
                        i2 = n84Var3.b(lb3Var, w11Var);
                        long N = this.d.N();
                        if (N > this.E.s + j) {
                            this.f.d();
                            iy8 iy8Var2 = this.E;
                            iy8Var2.I.post(iy8Var2.H);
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
                ije.a(this.c);
            } finally {
                if (i2 != 1 && this.d.N() != -1) {
                    this.h.a = this.d.N();
                }
                ije.a(this.c);
            }
        }
    }

    public final w73 b(long j, String str) {
        Map map = iy8.l0;
        if (str != null && !str.startsWith("W/")) {
            kp kpVar = new kp(4);
            kpVar.y(map.entrySet());
            kpVar.x("If-Range", str);
            map = kpVar.e();
        }
        Map map2 = Collections.EMPTY_MAP;
        String str2 = this.E.r;
        Uri uri = this.b;
        yye.l(uri, "The uri must be set.");
        return new w73(uri, 1, null, map, j, -1L, str2, 6);
    }

    @Override
    public final void c() {
        this.n = true;
    }
}
