package defpackage;

import android.media.metrics.LogSessionId;
import android.util.Pair;
import android.view.Surface;
import j$.util.Objects;
public final class vje {
    public final xo2 a;
    public final cx4 b;
    public final tq9 c;
    public final t06 d;
    public final y6e e;
    public final jq2 f;
    public final String g;
    public final int h;
    public final LogSessionId i;
    public yzb j;
    public volatile rf3 k;
    public volatile int l;
    public volatile boolean m;

    public vje(xo2 xo2Var, cx4 cx4Var, tq9 tq9Var, t06 t06Var, y6e y6eVar, jq2 jq2Var, LogSessionId logSessionId) {
        boolean z;
        String str;
        lq2 lq2Var = cx4Var.L;
        if (lq2Var != null) {
            z = true;
        } else {
            z = false;
        }
        i4h.f(z);
        this.a = xo2Var;
        this.b = cx4Var;
        this.c = tq9Var;
        this.d = t06Var;
        this.e = y6eVar;
        this.f = jq2Var;
        this.i = logSessionId;
        String str2 = cx4Var.t;
        str2.getClass();
        String str3 = "video/hevc";
        if (y6eVar != null && (str = y6eVar.c) != null) {
            str2 = str;
        } else if (vt7.k(str2)) {
            str2 = "video/hevc";
        }
        int i = y6eVar != null ? y6eVar.d : 0;
        if (i == 0 && lq2.h(lq2Var) && ka4.f(str2, lq2Var).isEmpty()) {
            if (ka4.f("video/hevc", lq2Var).isEmpty()) {
                i = 2;
            }
            Pair create = Pair.create(str3, Integer.valueOf(i));
            this.g = (String) create.first;
            this.h = ((Integer) create.second).intValue();
        }
        str3 = str2;
        Pair create2 = Pair.create(str3, Integer.valueOf(i));
        this.g = (String) create2.first;
        this.h = ((Integer) create2.second).intValue();
    }

    public final yzb a(int i, int i2) {
        lq2 lq2Var;
        if (this.m) {
            return null;
        }
        yzb yzbVar = this.j;
        if (yzbVar != null) {
            return yzbVar;
        }
        if (i < i2) {
            this.l = 90;
            i2 = i;
            i = i2;
        }
        if (this.b.G % 180 == this.l % 180) {
            this.l = this.b.G;
        }
        boolean z = false;
        if (!this.c.contains(Integer.valueOf(this.l))) {
            int i3 = (this.l + 180) % 360;
            if (this.c.contains(Integer.valueOf(i3))) {
                this.l = i3;
            } else {
                this.l = ((Integer) this.c.get(0)).intValue();
                int i4 = i2;
                i2 = i;
                i = i4;
            }
        }
        bx4 bx4Var = new bx4();
        bx4Var.z = i;
        bx4Var.A = i2;
        bx4Var.F = 0;
        bx4Var.a(this.b.F);
        bx4Var.s = vt7.n(this.g);
        cx4 cx4Var = this.b;
        if (lq2.h(cx4Var.L) && this.h != 0) {
            lq2Var = lq2.h;
        } else if (lq2.i.equals(cx4Var.L)) {
            lq2Var = lq2.h;
        } else {
            lq2Var = cx4Var.L;
            lq2Var.getClass();
        }
        bx4Var.K = lq2Var;
        cx4 cx4Var2 = new cx4(bx4Var);
        xo2 xo2Var = this.a;
        bx4 a = cx4Var2.a();
        a.s = vt7.n(paa.i(cx4Var2, this.d));
        this.k = xo2Var.e(new cx4(a), this.i);
        cx4 cx4Var3 = this.k.c;
        y6e y6eVar = this.e;
        if (y6eVar != null) {
            jq2 jq2Var = this.f;
            if (this.l != 0) {
                z = true;
            }
            int i5 = this.h;
            hs a2 = y6eVar.a();
            if (y6eVar.d != i5) {
                a2.b = i5;
            }
            if (!Objects.equals(cx4Var2.t, cx4Var3.t)) {
                a2.t(cx4Var3.t);
            }
            if (z) {
                int i6 = cx4Var2.A;
                int i7 = cx4Var3.A;
                if (i6 != i7) {
                    a2.a = i7;
                }
            } else {
                int i8 = cx4Var2.B;
                int i9 = cx4Var3.B;
                if (i8 != i9) {
                    a2.a = i9;
                }
            }
            jq2Var.A(a2.e());
        }
        Surface surface = this.k.e;
        surface.getClass();
        this.j = new yzb(surface, cx4Var3.A, cx4Var3.B, this.l, true);
        if (this.m) {
            this.k.i();
        }
        return this.j;
    }

    public final void b() {
        if (this.k != null) {
            rf3 rf3Var = this.k;
            if (!rf3Var.i.get()) {
                try {
                    Thread.sleep(100L);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
            je3.a(rf3Var.g, rf3Var.h);
            try {
                rf3Var.d.signalEndOfInputStream();
            } catch (RuntimeException e) {
                rmf.c("DefaultCodec", "MediaCodec error", e);
                throw rf3Var.b(e);
            }
        }
    }
}
