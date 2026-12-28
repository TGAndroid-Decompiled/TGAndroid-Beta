package defpackage;

import android.media.metrics.LogSessionId;
import android.util.Pair;
import android.view.Surface;
import j$.util.Objects;
public final class gaf {
    public final im2 a;
    public final dt4 b;
    public final oh9 c;
    public final dv5 d;
    public final aye e;
    public final un2 f;
    public final String g;
    public final int h;
    public final LogSessionId i;
    public aob j;
    public volatile uc3 k;
    public volatile int l;
    public volatile boolean m;

    public gaf(im2 im2Var, dt4 dt4Var, oh9 oh9Var, dv5 dv5Var, aye ayeVar, un2 un2Var, LogSessionId logSessionId) {
        boolean z;
        String str;
        wn2 wn2Var = dt4Var.L;
        if (wn2Var != null) {
            z = true;
        } else {
            z = false;
        }
        evh.f(z);
        this.a = im2Var;
        this.b = dt4Var;
        this.c = oh9Var;
        this.d = dv5Var;
        this.e = ayeVar;
        this.f = un2Var;
        this.i = logSessionId;
        String str2 = dt4Var.t;
        str2.getClass();
        String str3 = "video/hevc";
        if (ayeVar != null && (str = ayeVar.c) != null) {
            str2 = str;
        } else if (sm7.k(str2)) {
            str2 = "video/hevc";
        }
        int i = ayeVar != null ? ayeVar.d : 0;
        if (i == 0 && wn2.h(wn2Var) && u64.f(str2, wn2Var).isEmpty()) {
            if (u64.f("video/hevc", wn2Var).isEmpty()) {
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

    public final aob a(int i, int i2) {
        wn2 wn2Var;
        if (this.m) {
            return null;
        }
        aob aobVar = this.j;
        if (aobVar != null) {
            return aobVar;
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
        ct4 ct4Var = new ct4();
        ct4Var.z = i;
        ct4Var.A = i2;
        ct4Var.F = 0;
        ct4Var.a(this.b.F);
        ct4Var.s = sm7.n(this.g);
        dt4 dt4Var = this.b;
        if (wn2.h(dt4Var.L) && this.h != 0) {
            wn2Var = wn2.h;
        } else if (wn2.i.equals(dt4Var.L)) {
            wn2Var = wn2.h;
        } else {
            wn2Var = dt4Var.L;
            wn2Var.getClass();
        }
        ct4Var.K = wn2Var;
        dt4 dt4Var2 = new dt4(ct4Var);
        im2 im2Var = this.a;
        ct4 a = dt4Var2.a();
        a.s = sm7.n(a1a.i(dt4Var2, this.d));
        this.k = im2Var.i(new dt4(a), this.i);
        dt4 dt4Var3 = this.k.c;
        aye ayeVar = this.e;
        if (ayeVar != null) {
            un2 un2Var = this.f;
            if (this.l != 0) {
                z = true;
            }
            int i5 = this.h;
            ur a2 = ayeVar.a();
            if (ayeVar.d != i5) {
                a2.b = i5;
            }
            if (!Objects.equals(dt4Var2.t, dt4Var3.t)) {
                a2.t(dt4Var3.t);
            }
            if (z) {
                int i6 = dt4Var2.A;
                int i7 = dt4Var3.A;
                if (i6 != i7) {
                    a2.a = i7;
                }
            } else {
                int i8 = dt4Var2.B;
                int i9 = dt4Var3.B;
                if (i8 != i9) {
                    a2.a = i9;
                }
            }
            un2Var.E(a2.e());
        }
        Surface surface = this.k.e;
        surface.getClass();
        this.j = new aob(surface, dt4Var3.A, dt4Var3.B, this.l, true);
        if (this.m) {
            this.k.i();
        }
        return this.j;
    }

    public final void b() {
        if (this.k != null) {
            uc3 uc3Var = this.k;
            if (!uc3Var.i.get()) {
                try {
                    Thread.sleep(100L);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
            mb3.a(uc3Var.g, uc3Var.h);
            try {
                uc3Var.d.signalEndOfInputStream();
            } catch (RuntimeException e) {
                cdg.c("DefaultCodec", "MediaCodec error", e);
                throw uc3Var.b(e);
            }
        }
    }
}
