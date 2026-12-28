package defpackage;

import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public final class q49 implements jh6 {
    public final t49 H;
    public final Uri b;
    public final cab c;
    public final w37 d;
    public final t49 e;
    public final qt2 f;
    public volatile boolean n;
    public long s;
    public axe x;
    public boolean y;
    public final o31 h = new Object();
    public boolean r = true;
    public final long a = eh6.h.getAndIncrement();
    public n93 w = b(0, null);

    public q49(t49 t49Var, Uri uri, h93 h93Var, w37 w37Var, t49 t49Var2, qt2 qt2Var) {
        this.H = t49Var;
        this.b = uri;
        this.c = new cab(h93Var);
        this.d = w37Var;
        this.e = t49Var2;
        this.f = qt2Var;
    }

    @Override
    public final void a() {
        z83 z83Var;
        wb4 wb4Var;
        int i;
        int i2 = 0;
        String str = null;
        while (i2 == 0 && !this.n) {
            try {
                long j = this.h.a;
                n93 b = b(j, str);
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
                    t49 t49Var = this.H;
                    t49Var.L.post(new n49(t49Var, (byte) 0));
                }
                long j2 = open;
                this.H.N = fs5.d(this.c.a.getResponseHeaders());
                cab cabVar = this.c;
                fs5 fs5Var = this.H.N;
                if (fs5Var != null && (i = fs5Var.f) != -1) {
                    z83Var = new ds5(cabVar, i, this);
                    axe z = this.H.z(new s49(0, true));
                    this.x = z;
                    z.g(t49.p0);
                } else {
                    z83Var = cabVar;
                }
                this.d.S(z83Var, this.b, this.c.a.getResponseHeaders(), j, j2, this.e);
                if (this.H.N != null && (wb4Var = (wb4) this.d.c) != null) {
                    wb4 a = wb4Var.a();
                    if (a instanceof co7) {
                        ((co7) a).t = true;
                    }
                }
                if (this.r) {
                    w37 w37Var = this.d;
                    long j3 = this.s;
                    wb4 wb4Var2 = (wb4) w37Var.c;
                    wb4Var2.getClass();
                    wb4Var2.d(j, j3);
                    this.r = false;
                }
                while (i2 == 0 && !this.n) {
                    try {
                        this.f.a();
                        w37 w37Var2 = this.d;
                        o31 o31Var = this.h;
                        wb4 wb4Var3 = (wb4) w37Var2.c;
                        wb4Var3.getClass();
                        sd3 sd3Var = (sd3) w37Var2.d;
                        sd3Var.getClass();
                        i2 = wb4Var3.b(sd3Var, o31Var);
                        long K = this.d.K();
                        if (K > this.H.s + j) {
                            this.f.d();
                            t49 t49Var2 = this.H;
                            t49Var2.L.post(t49Var2.K);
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
                ggh.a(this.c);
            } finally {
                if (i2 != 1 && this.d.K() != -1) {
                    this.h.a = this.d.K();
                }
                ggh.a(this.c);
            }
        }
    }

    public final n93 b(long j, String str) {
        Map map = t49.o0;
        if (str != null && !str.startsWith("W/")) {
            wq wqVar = new wq(4);
            wqVar.y(map.entrySet());
            wqVar.x("If-Range", str);
            map = wqVar.e();
        }
        Map map2 = Collections.EMPTY_MAP;
        String str2 = this.H.r;
        Uri uri = this.b;
        evh.l(uri, "The uri must be set.");
        return new n93(uri, 1, null, map, j, -1L, str2, 6);
    }

    @Override
    public final void e() {
        this.n = true;
    }
}
