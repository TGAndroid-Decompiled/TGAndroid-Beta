package defpackage;

import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public final class oy8 implements nc6 {
    public final ry8 E;
    public final Uri b;
    public final v4b c;
    public final oz6 d;
    public final ry8 e;
    public final us2 f;
    public volatile boolean n;
    public long s;
    public y4c x;
    public boolean y;
    public final v21 h = new Object();
    public boolean r = true;
    public final long a = ic6.h.getAndIncrement();
    public v83 w = b(0, null);

    public oy8(ry8 ry8Var, Uri uri, p83 p83Var, oz6 oz6Var, ry8 ry8Var2, us2 us2Var) {
        this.E = ry8Var;
        this.b = uri;
        this.c = new v4b(p83Var);
        this.d = oz6Var;
        this.e = ry8Var2;
        this.f = us2Var;
    }

    @Override
    public final void a() {
        h83 h83Var;
        h94 h94Var;
        int i;
        int i2 = 0;
        String str = null;
        while (i2 == 0 && !this.n) {
            try {
                long j = this.h.a;
                v83 b = b(j, str);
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
                    ry8 ry8Var = this.E;
                    ry8Var.I.post(new ly8(ry8Var, (byte) 0));
                }
                long j2 = open;
                this.E.K = ln5.d(this.c.a.getResponseHeaders());
                v4b v4bVar = this.c;
                ln5 ln5Var = this.E.K;
                if (ln5Var != null && (i = ln5Var.f) != -1) {
                    h83Var = new jn5(v4bVar, i, this);
                    y4c y = this.E.y(new qy8(0, true));
                    this.x = y;
                    y.g(ry8.m0);
                } else {
                    h83Var = v4bVar;
                }
                this.d.V(h83Var, this.b, this.c.a.getResponseHeaders(), j, j2, this.e);
                if (this.E.K != null && (h94Var = (h94) this.d.c) != null) {
                    h94 a = h94Var.a();
                    if (a instanceof vj7) {
                        ((vj7) a).t = true;
                    }
                }
                if (this.r) {
                    oz6 oz6Var = this.d;
                    long j3 = this.s;
                    h94 h94Var2 = (h94) oz6Var.c;
                    h94Var2.getClass();
                    h94Var2.d(j, j3);
                    this.r = false;
                }
                while (i2 == 0 && !this.n) {
                    try {
                        us2 us2Var = this.f;
                        synchronized (us2Var) {
                            while (!us2Var.b) {
                                us2Var.a.getClass();
                                us2Var.wait();
                            }
                        }
                        oz6 oz6Var2 = this.d;
                        v21 v21Var = this.h;
                        h94 h94Var3 = (h94) oz6Var2.c;
                        h94Var3.getClass();
                        kc3 kc3Var = (kc3) oz6Var2.d;
                        kc3Var.getClass();
                        i2 = h94Var3.b(kc3Var, v21Var);
                        long N = this.d.N();
                        if (N > this.E.s + j) {
                            this.f.d();
                            ry8 ry8Var2 = this.E;
                            ry8Var2.I.post(ry8Var2.H);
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
                wje.a(this.c);
            } finally {
                if (i2 != 1 && this.d.N() != -1) {
                    this.h.a = this.d.N();
                }
                wje.a(this.c);
            }
        }
    }

    public final v83 b(long j, String str) {
        Map map = ry8.l0;
        if (str != null && !str.startsWith("W/")) {
            kq kqVar = new kq(4);
            kqVar.y(map.entrySet());
            kqVar.x("If-Range", str);
            map = kqVar.f();
        }
        Map map2 = Collections.EMPTY_MAP;
        String str2 = this.E.r;
        Uri uri = this.b;
        kze.l(uri, "The uri must be set.");
        return new v83(uri, 1, null, map, j, -1L, str2, 6);
    }

    @Override
    public final void c() {
        this.n = true;
    }
}
