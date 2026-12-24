package defpackage;

import android.media.metrics.LogSessionId;
import android.util.Pair;
import android.view.Surface;
import j$.util.Objects;
public final class q0d {
    public final fp2 a;
    public final ix4 b;
    public final zq9 c;
    public final b16 d;
    public final unc e;
    public final rq2 f;
    public final String g;
    public final int h;
    public final LogSessionId i;
    public f0c j;
    public volatile zf3 k;
    public volatile int l;
    public volatile boolean m;

    public q0d(fp2 fp2Var, ix4 ix4Var, zq9 zq9Var, b16 b16Var, unc uncVar, rq2 rq2Var, LogSessionId logSessionId) {
        boolean z;
        String str;
        tq2 tq2Var = ix4Var.L;
        if (tq2Var != null) {
            z = true;
        } else {
            z = false;
        }
        alf.f(z);
        this.a = fp2Var;
        this.b = ix4Var;
        this.c = zq9Var;
        this.d = b16Var;
        this.e = uncVar;
        this.f = rq2Var;
        this.i = logSessionId;
        String str2 = ix4Var.t;
        str2.getClass();
        String str3 = "video/hevc";
        if (uncVar != null && (str = uncVar.c) != null) {
            str2 = str;
        } else if (zt7.k(str2)) {
            str2 = "video/hevc";
        }
        int i = uncVar != null ? uncVar.d : 0;
        if (i == 0 && tq2.h(tq2Var) && qa4.f(str2, tq2Var).isEmpty()) {
            if (qa4.f("video/hevc", tq2Var).isEmpty()) {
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

    public final f0c a(int i, int i2) {
        tq2 tq2Var;
        if (this.m) {
            return null;
        }
        f0c f0cVar = this.j;
        if (f0cVar != null) {
            return f0cVar;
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
        hx4 hx4Var = new hx4();
        hx4Var.z = i;
        hx4Var.A = i2;
        hx4Var.F = 0;
        hx4Var.a(this.b.F);
        hx4Var.s = zt7.n(this.g);
        ix4 ix4Var = this.b;
        if (tq2.h(ix4Var.L) && this.h != 0) {
            tq2Var = tq2.h;
        } else if (tq2.i.equals(ix4Var.L)) {
            tq2Var = tq2.h;
        } else {
            tq2Var = ix4Var.L;
            tq2Var.getClass();
        }
        hx4Var.K = tq2Var;
        ix4 ix4Var2 = new ix4(hx4Var);
        fp2 fp2Var = this.a;
        hx4 a = ix4Var2.a();
        a.s = zt7.n(xaa.i(ix4Var2, this.d));
        this.k = fp2Var.d(new ix4(a), this.i);
        ix4 ix4Var3 = this.k.c;
        unc uncVar = this.e;
        if (uncVar != null) {
            rq2 rq2Var = this.f;
            if (this.l != 0) {
                z = true;
            }
            int i5 = this.h;
            js a2 = uncVar.a();
            if (uncVar.d != i5) {
                a2.b = i5;
            }
            if (!Objects.equals(ix4Var2.t, ix4Var3.t)) {
                a2.t(ix4Var3.t);
            }
            if (z) {
                int i6 = ix4Var2.A;
                int i7 = ix4Var3.A;
                if (i6 != i7) {
                    a2.a = i7;
                }
            } else {
                int i8 = ix4Var2.B;
                int i9 = ix4Var3.B;
                if (i8 != i9) {
                    a2.a = i9;
                }
            }
            rq2Var.C(a2.e());
        }
        Surface surface = this.k.e;
        surface.getClass();
        this.j = new f0c(surface, ix4Var3.A, ix4Var3.B, this.l, true);
        if (this.m) {
            this.k.i();
        }
        return this.j;
    }

    public final void b() {
        if (this.k != null) {
            zf3 zf3Var = this.k;
            if (!zf3Var.i.get()) {
                try {
                    Thread.sleep(100L);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
            re3.a(zf3Var.g, zf3Var.h);
            try {
                zf3Var.d.signalEndOfInputStream();
            } catch (RuntimeException e) {
                j3e.c("DefaultCodec", "MediaCodec error", e);
                throw zf3Var.b(e);
            }
        }
    }
}
