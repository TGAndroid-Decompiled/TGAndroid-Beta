package defpackage;

import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public final class nd9 implements pn6 {
    public final qd9 H;
    public final Uri b;
    public final jlb c;
    public final ta7 d;
    public final qd9 e;
    public final fw2 f;
    public volatile boolean n;
    public long s;
    public z5e x;
    public boolean y;
    public final q41 h = new Object();
    public boolean r = true;
    public final long a = kn6.h.getAndIncrement();
    public kc3 w = b(0, null);

    public nd9(qd9 qd9Var, Uri uri, ec3 ec3Var, ta7 ta7Var, qd9 qd9Var2, fw2 fw2Var) {
        this.H = qd9Var;
        this.b = uri;
        this.c = new jlb(ec3Var);
        this.d = ta7Var;
        this.e = qd9Var2;
        this.f = fw2Var;
    }

    @Override
    public final void a() {
        wb3 wb3Var;
        mf4 mf4Var;
        int i;
        int i2 = 0;
        String str = null;
        while (i2 == 0 && !this.n) {
            try {
                long j = this.h.a;
                kc3 b = b(j, str);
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
                    qd9 qd9Var = this.H;
                    qd9Var.L.post(new kd9(qd9Var, (byte) 0));
                }
                long j2 = open;
                this.H.N = ux5.d(this.c.a.getResponseHeaders());
                jlb jlbVar = this.c;
                ux5 ux5Var = this.H.N;
                if (ux5Var != null && (i = ux5Var.f) != -1) {
                    wb3Var = new sx5(jlbVar, i, this);
                    z5e z = this.H.z(new pd9(0, true));
                    this.x = z;
                    z.g(qd9.p0);
                } else {
                    wb3Var = jlbVar;
                }
                this.d.Z(wb3Var, this.b, this.c.a.getResponseHeaders(), j, j2, this.e);
                if (this.H.N != null && (mf4Var = (mf4) this.d.c) != null) {
                    mf4 a = mf4Var.a();
                    if (a instanceof fv7) {
                        ((fv7) a).t = true;
                    }
                }
                if (this.r) {
                    ta7 ta7Var = this.d;
                    long j3 = this.s;
                    mf4 mf4Var2 = (mf4) ta7Var.c;
                    mf4Var2.getClass();
                    mf4Var2.d(j, j3);
                    this.r = false;
                }
                while (i2 == 0 && !this.n) {
                    try {
                        this.f.a();
                        ta7 ta7Var2 = this.d;
                        q41 q41Var = this.h;
                        mf4 mf4Var3 = (mf4) ta7Var2.c;
                        mf4Var3.getClass();
                        pg3 pg3Var = (pg3) ta7Var2.d;
                        pg3Var.getClass();
                        i2 = mf4Var3.b(pg3Var, q41Var);
                        long O = this.d.O();
                        if (O > this.H.s + j) {
                            this.f.d();
                            qd9 qd9Var2 = this.H;
                            qd9Var2.L.post(qd9Var2.K);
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
                lpg.a(this.c);
            } finally {
                if (i2 != 1 && this.d.O() != -1) {
                    this.h.a = this.d.O();
                }
                lpg.a(this.c);
            }
        }
    }

    public final kc3 b(long j, String str) {
        Map map = qd9.o0;
        if (str != null && !str.startsWith("W/")) {
            jr jrVar = new jr(4);
            jrVar.y(map.entrySet());
            jrVar.x("If-Range", str);
            map = jrVar.f();
        }
        Map map2 = Collections.EMPTY_MAP;
        String str2 = this.H.r;
        Uri uri = this.b;
        i4h.l(uri, "The uri must be set.");
        return new kc3(uri, 1, null, map, j, -1L, str2, 6);
    }

    @Override
    public final void p() {
        this.n = true;
    }
}
