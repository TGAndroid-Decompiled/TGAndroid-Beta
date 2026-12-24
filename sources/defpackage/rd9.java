package defpackage;

import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public final class rd9 implements wn6 {
    public final ud9 H;
    public final Uri b;
    public final qlb c;
    public final bb7 d;
    public final ud9 e;
    public final nw2 f;
    public volatile boolean n;
    public long s;
    public vmc x;
    public boolean y;
    public final w41 h = new Object();
    public boolean r = true;
    public final long a = rn6.h.getAndIncrement();
    public sc3 w = b(0, null);

    public rd9(ud9 ud9Var, Uri uri, mc3 mc3Var, bb7 bb7Var, ud9 ud9Var2, nw2 nw2Var) {
        this.H = ud9Var;
        this.b = uri;
        this.c = new qlb(mc3Var);
        this.d = bb7Var;
        this.e = ud9Var2;
        this.f = nw2Var;
    }

    @Override
    public final void a() {
        ec3 ec3Var;
        tf4 tf4Var;
        int i;
        int i2 = 0;
        String str = null;
        while (i2 == 0 && !this.n) {
            try {
                long j = this.h.a;
                sc3 b = b(j, str);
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
                    ud9 ud9Var = this.H;
                    ud9Var.L.post(new od9(ud9Var, (byte) 0));
                }
                long j2 = open;
                this.H.N = dy5.d(this.c.a.getResponseHeaders());
                qlb qlbVar = this.c;
                dy5 dy5Var = this.H.N;
                if (dy5Var != null && (i = dy5Var.f) != -1) {
                    ec3Var = new by5(qlbVar, i, this);
                    vmc A = this.H.A(new td9(0, true));
                    this.x = A;
                    A.g(ud9.p0);
                } else {
                    ec3Var = qlbVar;
                }
                this.d.b0(ec3Var, this.b, this.c.a.getResponseHeaders(), j, j2, this.e);
                if (this.H.N != null && (tf4Var = (tf4) this.d.c) != null) {
                    tf4 a = tf4Var.a();
                    if (a instanceof jv7) {
                        ((jv7) a).t = true;
                    }
                }
                if (this.r) {
                    bb7 bb7Var = this.d;
                    long j3 = this.s;
                    tf4 tf4Var2 = (tf4) bb7Var.c;
                    tf4Var2.getClass();
                    tf4Var2.d(j, j3);
                    this.r = false;
                }
                while (i2 == 0 && !this.n) {
                    try {
                        this.f.a();
                        bb7 bb7Var2 = this.d;
                        w41 w41Var = this.h;
                        tf4 tf4Var3 = (tf4) bb7Var2.c;
                        tf4Var3.getClass();
                        xg3 xg3Var = (xg3) bb7Var2.d;
                        xg3Var.getClass();
                        i2 = tf4Var3.b(xg3Var, w41Var);
                        long S = this.d.S();
                        if (S > this.H.s + j) {
                            this.f.d();
                            ud9 ud9Var2 = this.H;
                            ud9Var2.L.post(ud9Var2.K);
                            j = S;
                        }
                    } catch (InterruptedException unused) {
                        throw new InterruptedIOException();
                    }
                }
                if (i2 == 1) {
                    i2 = 0;
                } else if (this.d.S() != -1) {
                    this.h.a = this.d.S();
                }
                b6f.a(this.c);
            } finally {
                if (i2 != 1 && this.d.S() != -1) {
                    this.h.a = this.d.S();
                }
                b6f.a(this.c);
            }
        }
    }

    public final sc3 b(long j, String str) {
        Map map = ud9.o0;
        if (str != null && !str.startsWith("W/")) {
            lr lrVar = new lr(4);
            lrVar.y(map.entrySet());
            lrVar.x("If-Range", str);
            map = lrVar.f();
        }
        Map map2 = Collections.EMPTY_MAP;
        String str2 = this.H.r;
        Uri uri = this.b;
        alf.l(uri, "The uri must be set.");
        return new sc3(uri, 1, null, map, j, -1L, str2, 6);
    }

    @Override
    public final void i() {
        this.n = true;
    }
}
