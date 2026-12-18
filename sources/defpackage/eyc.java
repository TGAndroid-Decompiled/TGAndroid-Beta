package defpackage;

import android.media.metrics.LogSessionId;
import android.util.Pair;
import android.view.Surface;
import j$.util.Objects;
public final class eyc {
    public final do2 a;
    public final ew4 b;
    public final hp9 c;
    public final uz5 d;
    public final qlc e;
    public final pp2 f;
    public final String g;
    public final int h;
    public final LogSessionId i;
    public dyb j;
    public volatile we3 k;
    public volatile int l;
    public volatile boolean m;

    public eyc(do2 do2Var, ew4 ew4Var, hp9 hp9Var, uz5 uz5Var, qlc qlcVar, pp2 pp2Var, LogSessionId logSessionId) {
        boolean z;
        String str;
        rp2 rp2Var = ew4Var.L;
        if (rp2Var != null) {
            z = true;
        } else {
            z = false;
        }
        nif.f(z);
        this.a = do2Var;
        this.b = ew4Var;
        this.c = hp9Var;
        this.d = uz5Var;
        this.e = qlcVar;
        this.f = pp2Var;
        this.i = logSessionId;
        String str2 = ew4Var.t;
        str2.getClass();
        String str3 = "video/hevc";
        if (qlcVar != null && (str = qlcVar.c) != null) {
            str2 = str;
        } else if (ns7.k(str2)) {
            str2 = "video/hevc";
        }
        int i = qlcVar != null ? qlcVar.d : 0;
        if (i == 0 && rp2.h(rp2Var) && j94.f(str2, rp2Var).isEmpty()) {
            if (j94.f("video/hevc", rp2Var).isEmpty()) {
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

    public final dyb a(int i, int i2) {
        rp2 rp2Var;
        if (this.m) {
            return null;
        }
        dyb dybVar = this.j;
        if (dybVar != null) {
            return dybVar;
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
        dw4 dw4Var = new dw4();
        dw4Var.z = i;
        dw4Var.A = i2;
        dw4Var.F = 0;
        dw4Var.a(this.b.F);
        dw4Var.s = ns7.n(this.g);
        ew4 ew4Var = this.b;
        if (rp2.h(ew4Var.L) && this.h != 0) {
            rp2Var = rp2.h;
        } else if (rp2.i.equals(ew4Var.L)) {
            rp2Var = rp2.h;
        } else {
            rp2Var = ew4Var.L;
            rp2Var.getClass();
        }
        dw4Var.K = rp2Var;
        ew4 ew4Var2 = new ew4(dw4Var);
        do2 do2Var = this.a;
        dw4 a = ew4Var2.a();
        a.s = ns7.n(j9a.i(ew4Var2, this.d));
        this.k = do2Var.d(new ew4(a), this.i);
        ew4 ew4Var3 = this.k.c;
        qlc qlcVar = this.e;
        if (qlcVar != null) {
            pp2 pp2Var = this.f;
            if (this.l != 0) {
                z = true;
            }
            int i5 = this.h;
            jr a2 = qlcVar.a();
            if (qlcVar.d != i5) {
                a2.b = i5;
            }
            if (!Objects.equals(ew4Var2.t, ew4Var3.t)) {
                a2.t(ew4Var3.t);
            }
            if (z) {
                int i6 = ew4Var2.A;
                int i7 = ew4Var3.A;
                if (i6 != i7) {
                    a2.a = i7;
                }
            } else {
                int i8 = ew4Var2.B;
                int i9 = ew4Var3.B;
                if (i8 != i9) {
                    a2.a = i9;
                }
            }
            pp2Var.C(a2.e());
        }
        Surface surface = this.k.e;
        surface.getClass();
        this.j = new dyb(surface, ew4Var3.A, ew4Var3.B, this.l, true);
        if (this.m) {
            this.k.i();
        }
        return this.j;
    }

    public final void b() {
        if (this.k != null) {
            we3 we3Var = this.k;
            if (!we3Var.i.get()) {
                try {
                    Thread.sleep(100L);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
            nd3.a(we3Var.g, we3Var.h);
            try {
                we3Var.d.signalEndOfInputStream();
            } catch (RuntimeException e) {
                v0e.c("DefaultCodec", "MediaCodec error", e);
                throw we3Var.b(e);
            }
        }
    }
}
