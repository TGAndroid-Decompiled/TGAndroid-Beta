package defpackage;

import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public final class oz8 implements wc6 {
    public final rz8 E;
    public final Uri b;
    public final v5b c;
    public final wz6 d;
    public final rz8 e;
    public final yr2 f;
    public volatile boolean n;
    public long s;
    public v5c x;
    public boolean y;
    public final w11 h = new Object();
    public boolean r = true;
    public final long a = rc6.h.getAndIncrement();
    public z73 w = b(0, null);

    public oz8(rz8 rz8Var, Uri uri, t73 t73Var, wz6 wz6Var, rz8 rz8Var2, yr2 yr2Var) {
        this.E = rz8Var;
        this.b = uri;
        this.c = new v5b(t73Var);
        this.d = wz6Var;
        this.e = rz8Var2;
        this.f = yr2Var;
    }

    @Override
    public final void a() {
        l73 l73Var;
        p84 p84Var;
        int i;
        int i2 = 0;
        String str = null;
        while (i2 == 0 && !this.n) {
            try {
                long j = this.h.a;
                z73 b = b(j, str);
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
                    rz8 rz8Var = this.E;
                    rz8Var.I.post(new lz8(rz8Var, (byte) 0));
                }
                long j2 = open;
                this.E.K = un5.d(this.c.a.getResponseHeaders());
                v5b v5bVar = this.c;
                un5 un5Var = this.E.K;
                if (un5Var != null && (i = un5Var.f) != -1) {
                    l73Var = new sn5(v5bVar, i, this);
                    v5c y = this.E.y(new qz8(0, true));
                    this.x = y;
                    y.g(rz8.m0);
                } else {
                    l73Var = v5bVar;
                }
                this.d.V(l73Var, this.b, this.c.a.getResponseHeaders(), j, j2, this.e);
                if (this.E.K != null && (p84Var = (p84) this.d.c) != null) {
                    p84 a = p84Var.a();
                    if (a instanceof ck7) {
                        ((ck7) a).t = true;
                    }
                }
                if (this.r) {
                    wz6 wz6Var = this.d;
                    long j3 = this.s;
                    p84 p84Var2 = (p84) wz6Var.c;
                    p84Var2.getClass();
                    p84Var2.d(j, j3);
                    this.r = false;
                }
                while (i2 == 0 && !this.n) {
                    try {
                        yr2 yr2Var = this.f;
                        synchronized (yr2Var) {
                            while (!yr2Var.b) {
                                yr2Var.a.getClass();
                                yr2Var.wait();
                            }
                        }
                        wz6 wz6Var2 = this.d;
                        w11 w11Var = this.h;
                        p84 p84Var3 = (p84) wz6Var2.c;
                        p84Var3.getClass();
                        ob3 ob3Var = (ob3) wz6Var2.d;
                        ob3Var.getClass();
                        i2 = p84Var3.b(ob3Var, w11Var);
                        long N = this.d.N();
                        if (N > this.E.s + j) {
                            this.f.d();
                            rz8 rz8Var2 = this.E;
                            rz8Var2.I.post(rz8Var2.H);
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
                tle.a(this.c);
            } finally {
                if (i2 != 1 && this.d.N() != -1) {
                    this.h.a = this.d.N();
                }
                tle.a(this.c);
            }
        }
    }

    public final z73 b(long j, String str) {
        Map map = rz8.l0;
        if (str != null && !str.startsWith("W/")) {
            kp kpVar = new kp(4);
            kpVar.y(map.entrySet());
            kpVar.x("If-Range", str);
            map = kpVar.e();
        }
        Map map2 = Collections.EMPTY_MAP;
        String str2 = this.E.r;
        Uri uri = this.b;
        u0f.l(uri, "The uri must be set.");
        return new z73(uri, 1, null, map, j, -1L, str2, 6);
    }

    @Override
    public final void c() {
        this.n = true;
    }
}
