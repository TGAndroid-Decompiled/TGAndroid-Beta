package defpackage;

import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public final class i69 implements nh6 {
    public final l69 H;
    public final Uri b;
    public final vbb c;
    public final d57 d;
    public final l69 e;
    public final rt2 f;
    public volatile boolean n;
    public long s;
    public e0f x;
    public boolean y;
    public final p31 h = new Object();
    public boolean r = true;
    public final long a = ih6.h.getAndIncrement();
    public o93 w = b(0, null);

    public i69(l69 l69Var, Uri uri, i93 i93Var, d57 d57Var, l69 l69Var2, rt2 rt2Var) {
        this.H = l69Var;
        this.b = uri;
        this.c = new vbb(i93Var);
        this.d = d57Var;
        this.e = l69Var2;
        this.f = rt2Var;
    }

    @Override
    public final void a() {
        a93 a93Var;
        xb4 xb4Var;
        int i;
        int i2 = 0;
        String str = null;
        while (i2 == 0 && !this.n) {
            try {
                long j = this.h.a;
                o93 b = b(j, str);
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
                    l69 l69Var = this.H;
                    l69Var.L.post(new f69(l69Var, (byte) 0));
                }
                long j2 = open;
                this.H.N = hs5.d(this.c.a.getResponseHeaders());
                vbb vbbVar = this.c;
                hs5 hs5Var = this.H.N;
                if (hs5Var != null && (i = hs5Var.f) != -1) {
                    a93Var = new fs5(vbbVar, i, this);
                    e0f z = this.H.z(new k69(0, true));
                    this.x = z;
                    z.g(l69.p0);
                } else {
                    a93Var = vbbVar;
                }
                this.d.S(a93Var, this.b, this.c.a.getResponseHeaders(), j, j2, this.e);
                if (this.H.N != null && (xb4Var = (xb4) this.d.c) != null) {
                    xb4 a = xb4Var.a();
                    if (a instanceof hp7) {
                        ((hp7) a).t = true;
                    }
                }
                if (this.r) {
                    d57 d57Var = this.d;
                    long j3 = this.s;
                    xb4 xb4Var2 = (xb4) d57Var.c;
                    xb4Var2.getClass();
                    xb4Var2.d(j, j3);
                    this.r = false;
                }
                while (i2 == 0 && !this.n) {
                    try {
                        this.f.a();
                        d57 d57Var2 = this.d;
                        p31 p31Var = this.h;
                        xb4 xb4Var3 = (xb4) d57Var2.c;
                        xb4Var3.getClass();
                        td3 td3Var = (td3) d57Var2.d;
                        td3Var.getClass();
                        i2 = xb4Var3.b(td3Var, p31Var);
                        long K = this.d.K();
                        if (K > this.H.s + j) {
                            this.f.d();
                            l69 l69Var2 = this.H;
                            l69Var2.L.post(l69Var2.K);
                            j = K;
                        }
                    } catch (InterruptedException unused) {
                        throw new InterruptedIOException();
                    }
                }
                if (i2 == 1) {
                    i2 = 0;
                } else if (this.d.K() != -1) {
                    this.h.a = this.d.K();
                }
                zjh.a(this.c);
            } finally {
                if (i2 != 1 && this.d.K() != -1) {
                    this.h.a = this.d.K();
                }
                zjh.a(this.c);
            }
        }
    }

    public final o93 b(long j, String str) {
        Map map = l69.o0;
        if (str != null && !str.startsWith("W/")) {
            wq wqVar = new wq(4);
            wqVar.y(map.entrySet());
            wqVar.x("If-Range", str);
            map = wqVar.e();
        }
        Map map2 = Collections.EMPTY_MAP;
        String str2 = this.H.r;
        Uri uri = this.b;
        wyh.l(uri, "The uri must be set.");
        return new o93(uri, 1, null, map, j, -1L, str2, 6);
    }

    @Override
    public final void e() {
        this.n = true;
    }
}
