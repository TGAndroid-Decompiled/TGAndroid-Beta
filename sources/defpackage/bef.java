package defpackage;

import android.media.metrics.LogSessionId;
import android.util.Pair;
import android.view.Surface;
import j$.util.Objects;
public final class bef {
    public final jm2 a;
    public final et4 b;
    public final gj9 c;
    public final fv5 d;
    public final d1f e;
    public final vn2 f;
    public final String g;
    public final int h;
    public final LogSessionId i;
    public iqb j;
    public volatile vc3 k;
    public volatile int l;
    public volatile boolean m;

    public bef(jm2 jm2Var, et4 et4Var, gj9 gj9Var, fv5 fv5Var, d1f d1fVar, vn2 vn2Var, LogSessionId logSessionId) {
        boolean z;
        String str;
        xn2 xn2Var = et4Var.L;
        if (xn2Var != null) {
            z = true;
        } else {
            z = false;
        }
        wyh.f(z);
        this.a = jm2Var;
        this.b = et4Var;
        this.c = gj9Var;
        this.d = fv5Var;
        this.e = d1fVar;
        this.f = vn2Var;
        this.i = logSessionId;
        String str2 = et4Var.t;
        str2.getClass();
        String str3 = "video/hevc";
        if (d1fVar != null && (str = d1fVar.c) != null) {
            str2 = str;
        } else if (xn7.k(str2)) {
            str2 = "video/hevc";
        }
        int i = d1fVar != null ? d1fVar.d : 0;
        if (i == 0 && xn2.h(xn2Var) && v64.f(str2, xn2Var).isEmpty()) {
            if (v64.f("video/hevc", xn2Var).isEmpty()) {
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

    public final iqb a(int i, int i2) {
        xn2 xn2Var;
        if (this.m) {
            return null;
        }
        iqb iqbVar = this.j;
        if (iqbVar != null) {
            return iqbVar;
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
        dt4 dt4Var = new dt4();
        dt4Var.z = i;
        dt4Var.A = i2;
        dt4Var.F = 0;
        dt4Var.a(this.b.F);
        dt4Var.s = xn7.n(this.g);
        et4 et4Var = this.b;
        if (xn2.h(et4Var.L) && this.h != 0) {
            xn2Var = xn2.h;
        } else if (xn2.i.equals(et4Var.L)) {
            xn2Var = xn2.h;
        } else {
            xn2Var = et4Var.L;
            xn2Var.getClass();
        }
        dt4Var.K = xn2Var;
        et4 et4Var2 = new et4(dt4Var);
        jm2 jm2Var = this.a;
        dt4 a = et4Var2.a();
        a.s = xn7.n(t2a.i(et4Var2, this.d));
        this.k = jm2Var.i(new et4(a), this.i);
        et4 et4Var3 = this.k.c;
        d1f d1fVar = this.e;
        if (d1fVar != null) {
            vn2 vn2Var = this.f;
            if (this.l != 0) {
                z = true;
            }
            int i5 = this.h;
            ur a2 = d1fVar.a();
            if (d1fVar.d != i5) {
                a2.b = i5;
            }
            if (!Objects.equals(et4Var2.t, et4Var3.t)) {
                a2.t(et4Var3.t);
            }
            if (z) {
                int i6 = et4Var2.A;
                int i7 = et4Var3.A;
                if (i6 != i7) {
                    a2.a = i7;
                }
            } else {
                int i8 = et4Var2.B;
                int i9 = et4Var3.B;
                if (i8 != i9) {
                    a2.a = i9;
                }
            }
            vn2Var.E(a2.e());
        }
        Surface surface = this.k.e;
        surface.getClass();
        this.j = new iqb(surface, et4Var3.A, et4Var3.B, this.l, true);
        if (this.m) {
            this.k.i();
        }
        return this.j;
    }

    public final void b() {
        if (this.k != null) {
            vc3 vc3Var = this.k;
            if (!vc3Var.i.get()) {
                try {
                    Thread.sleep(100L);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
            nb3.a(vc3Var.g, vc3Var.h);
            try {
                vc3Var.d.signalEndOfInputStream();
            } catch (RuntimeException e) {
                tgg.c("DefaultCodec", "MediaCodec error", e);
                throw vc3Var.b(e);
            }
        }
    }
}
