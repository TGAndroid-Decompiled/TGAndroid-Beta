package defpackage;

import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public final class k49 implements jg6 {
    public final n49 E;
    public final Uri b;
    public final mab c;
    public final j37 d;
    public final n49 e;
    public final tt2 f;
    public volatile boolean n;
    public long s;
    public jac x;
    public boolean y;
    public final e31 h = new Object();
    public boolean r = true;
    public final long a = eg6.h.getAndIncrement();
    public w93 w = b(0, null);

    public k49(n49 n49Var, Uri uri, q93 q93Var, j37 j37Var, n49 n49Var2, tt2 tt2Var) {
        this.E = n49Var;
        this.b = uri;
        this.c = new mab(q93Var);
        this.d = j37Var;
        this.e = n49Var2;
        this.f = tt2Var;
    }

    @Override
    public final void a() {
        i93 i93Var;
        ma4 ma4Var;
        int i;
        int i2 = 0;
        String str = null;
        while (i2 == 0 && !this.n) {
            try {
                long j = this.h.a;
                w93 b = b(j, str);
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
                    n49 n49Var = this.E;
                    n49Var.I.post(new h49(n49Var, (byte) 0));
                }
                long j2 = open;
                this.E.K = fr5.d(this.c.a.getResponseHeaders());
                mab mabVar = this.c;
                fr5 fr5Var = this.E.K;
                if (fr5Var != null && (i = fr5Var.f) != -1) {
                    i93Var = new dr5(mabVar, i, this);
                    jac y = this.E.y(new m49(0, true));
                    this.x = y;
                    y.g(n49.m0);
                } else {
                    i93Var = mabVar;
                }
                this.d.Z(i93Var, this.b, this.c.a.getResponseHeaders(), j, j2, this.e);
                if (this.E.K != null && (ma4Var = (ma4) this.d.c) != null) {
                    ma4 a = ma4Var.a();
                    if (a instanceof qn7) {
                        ((qn7) a).t = true;
                    }
                }
                if (this.r) {
                    j37 j37Var = this.d;
                    long j3 = this.s;
                    ma4 ma4Var2 = (ma4) j37Var.c;
                    ma4Var2.getClass();
                    ma4Var2.d(j, j3);
                    this.r = false;
                }
                while (i2 == 0 && !this.n) {
                    try {
                        tt2 tt2Var = this.f;
                        synchronized (tt2Var) {
                            while (!tt2Var.b) {
                                tt2Var.a.getClass();
                                tt2Var.wait();
                            }
                        }
                        j37 j37Var2 = this.d;
                        e31 e31Var = this.h;
                        ma4 ma4Var3 = (ma4) j37Var2.c;
                        ma4Var3.getClass();
                        md3 md3Var = (md3) j37Var2.d;
                        md3Var.getClass();
                        i2 = ma4Var3.b(md3Var, e31Var);
                        long R = this.d.R();
                        if (R > this.E.s + j) {
                            this.f.d();
                            n49 n49Var2 = this.E;
                            n49Var2.I.post(n49Var2.H);
                            j = R;
                        }
                    } catch (InterruptedException unused) {
                        throw new InterruptedIOException();
                    }
                }
                if (i2 == 1) {
                    i2 = 0;
                } else if (this.d.R() != -1) {
                    this.h.a = this.d.R();
                }
                pqe.a(this.c);
            } finally {
                if (i2 != 1 && this.d.R() != -1) {
                    this.h.a = this.d.R();
                }
                pqe.a(this.c);
            }
        }
    }

    public final w93 b(long j, String str) {
        Map map = n49.l0;
        if (str != null && !str.startsWith("W/")) {
            jq jqVar = new jq(4);
            jqVar.y(map.entrySet());
            jqVar.x("If-Range", str);
            map = jqVar.f();
        }
        Map map2 = Collections.EMPTY_MAP;
        String str2 = this.E.r;
        Uri uri = this.b;
        p5f.l(uri, "The uri must be set.");
        return new w93(uri, 1, null, map, j, -1L, str2, 6);
    }

    @Override
    public final void c() {
        this.n = true;
    }
}
