package defpackage;

import android.media.metrics.LogSessionId;
import android.util.Pair;
import android.view.Surface;
import j$.util.Objects;
public final class ezc {
    public final dp2 a;
    public final gx4 b;
    public final zp9 c;
    public final x06 d;
    public final mmc e;
    public final pq2 f;
    public final String g;
    public final int h;
    public final LogSessionId i;
    public yyb j;
    public volatile xf3 k;
    public volatile int l;
    public volatile boolean m;

    public ezc(dp2 dp2Var, gx4 gx4Var, zp9 zp9Var, x06 x06Var, mmc mmcVar, pq2 pq2Var, LogSessionId logSessionId) {
        boolean z;
        String str;
        rq2 rq2Var = gx4Var.L;
        if (rq2Var != null) {
            z = true;
        } else {
            z = false;
        }
        tjf.f(z);
        this.a = dp2Var;
        this.b = gx4Var;
        this.c = zp9Var;
        this.d = x06Var;
        this.e = mmcVar;
        this.f = pq2Var;
        this.i = logSessionId;
        String str2 = gx4Var.t;
        str2.getClass();
        String str3 = "video/hevc";
        if (mmcVar != null && (str = mmcVar.c) != null) {
            str2 = str;
        } else if (lt7.k(str2)) {
            str2 = "video/hevc";
        }
        int i = mmcVar != null ? mmcVar.d : 0;
        if (i == 0 && rq2.h(rq2Var) && oa4.f(str2, rq2Var).isEmpty()) {
            if (oa4.f("video/hevc", rq2Var).isEmpty()) {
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

    public final yyb a(int i, int i2) {
        rq2 rq2Var;
        if (this.m) {
            return null;
        }
        yyb yybVar = this.j;
        if (yybVar != null) {
            return yybVar;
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
        fx4 fx4Var = new fx4();
        fx4Var.z = i;
        fx4Var.A = i2;
        fx4Var.F = 0;
        fx4Var.a(this.b.F);
        fx4Var.s = lt7.n(this.g);
        gx4 gx4Var = this.b;
        if (rq2.h(gx4Var.L) && this.h != 0) {
            rq2Var = rq2.h;
        } else if (rq2.i.equals(gx4Var.L)) {
            rq2Var = rq2.h;
        } else {
            rq2Var = gx4Var.L;
            rq2Var.getClass();
        }
        fx4Var.K = rq2Var;
        gx4 gx4Var2 = new gx4(fx4Var);
        dp2 dp2Var = this.a;
        fx4 a = gx4Var2.a();
        a.s = lt7.n(x9a.i(gx4Var2, this.d));
        this.k = dp2Var.d(new gx4(a), this.i);
        gx4 gx4Var3 = this.k.c;
        mmc mmcVar = this.e;
        if (mmcVar != null) {
            pq2 pq2Var = this.f;
            if (this.l != 0) {
                z = true;
            }
            int i5 = this.h;
            js a2 = mmcVar.a();
            if (mmcVar.d != i5) {
                a2.b = i5;
            }
            if (!Objects.equals(gx4Var2.t, gx4Var3.t)) {
                a2.t(gx4Var3.t);
            }
            if (z) {
                int i6 = gx4Var2.A;
                int i7 = gx4Var3.A;
                if (i6 != i7) {
                    a2.a = i7;
                }
            } else {
                int i8 = gx4Var2.B;
                int i9 = gx4Var3.B;
                if (i8 != i9) {
                    a2.a = i9;
                }
            }
            pq2Var.C(a2.e());
        }
        Surface surface = this.k.e;
        surface.getClass();
        this.j = new yyb(surface, gx4Var3.A, gx4Var3.B, this.l, true);
        if (this.m) {
            this.k.i();
        }
        return this.j;
    }

    public final void b() {
        if (this.k != null) {
            xf3 xf3Var = this.k;
            if (!xf3Var.i.get()) {
                try {
                    Thread.sleep(100L);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
            pe3.a(xf3Var.g, xf3Var.h);
            try {
                xf3Var.d.signalEndOfInputStream();
            } catch (RuntimeException e) {
                b2e.c("DefaultCodec", "MediaCodec error", e);
                throw xf3Var.b(e);
            }
        }
    }
}
