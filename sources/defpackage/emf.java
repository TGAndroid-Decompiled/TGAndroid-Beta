package defpackage;

import android.media.metrics.LogSessionId;
import android.util.Pair;
import android.view.Surface;
import j$.util.Objects;
public final class emf {
    public final wk2 a;
    public final qq4 b;
    public final wd9 c;
    public final vr5 d;
    public final n9f e;
    public final hm2 f;
    public final String g;
    public final int h;
    public final LogSessionId i;
    public xib j;
    public volatile gb3 k;
    public volatile int l;
    public volatile boolean m;

    public emf(wk2 wk2Var, qq4 qq4Var, wd9 wd9Var, vr5 vr5Var, n9f n9fVar, hm2 hm2Var, LogSessionId logSessionId) {
        boolean z;
        String str;
        jm2 jm2Var = qq4Var.L;
        if (jm2Var != null) {
            z = true;
        } else {
            z = false;
        }
        a7i.f(z);
        this.a = wk2Var;
        this.b = qq4Var;
        this.c = wd9Var;
        this.d = vr5Var;
        this.e = n9fVar;
        this.f = hm2Var;
        this.i = logSessionId;
        String str2 = qq4Var.t;
        str2.getClass();
        String str3 = "video/hevc";
        if (n9fVar != null && (str = n9fVar.c) != null) {
            str2 = str;
        } else if (rj7.k(str2)) {
            str2 = "video/hevc";
        }
        int i = n9fVar != null ? n9fVar.d : 0;
        if (i == 0 && jm2.h(jm2Var) && x44.f(str2, jm2Var).isEmpty()) {
            if (x44.f("video/hevc", jm2Var).isEmpty()) {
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

    public final xib a(int i, int i2) {
        jm2 jm2Var;
        if (this.m) {
            return null;
        }
        xib xibVar = this.j;
        if (xibVar != null) {
            return xibVar;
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
        pq4 pq4Var = new pq4();
        pq4Var.z = i;
        pq4Var.A = i2;
        pq4Var.F = 0;
        pq4Var.a(this.b.F);
        pq4Var.s = rj7.n(this.g);
        qq4 qq4Var = this.b;
        if (jm2.h(qq4Var.L) && this.h != 0) {
            jm2Var = jm2.h;
        } else if (jm2.i.equals(qq4Var.L)) {
            jm2Var = jm2.h;
        } else {
            jm2Var = qq4Var.L;
            jm2Var.getClass();
        }
        pq4Var.K = jm2Var;
        qq4 qq4Var2 = new qq4(pq4Var);
        wk2 wk2Var = this.a;
        pq4 a = qq4Var2.a();
        a.s = rj7.n(vw9.i(qq4Var2, this.d));
        this.k = wk2Var.g(new qq4(a), this.i);
        qq4 qq4Var3 = this.k.c;
        n9f n9fVar = this.e;
        if (n9fVar != null) {
            hm2 hm2Var = this.f;
            if (this.l != 0) {
                z = true;
            }
            int i5 = this.h;
            wr a2 = n9fVar.a();
            if (n9fVar.d != i5) {
                a2.b = i5;
            }
            if (!Objects.equals(qq4Var2.t, qq4Var3.t)) {
                a2.t(qq4Var3.t);
            }
            if (z) {
                int i6 = qq4Var2.A;
                int i7 = qq4Var3.A;
                if (i6 != i7) {
                    a2.a = i7;
                }
            } else {
                int i8 = qq4Var2.B;
                int i9 = qq4Var3.B;
                if (i8 != i9) {
                    a2.a = i9;
                }
            }
            hm2Var.H(a2.e());
        }
        Surface surface = this.k.e;
        surface.getClass();
        this.j = new xib(surface, qq4Var3.A, qq4Var3.B, this.l, true);
        if (this.m) {
            this.k.i();
        }
        return this.j;
    }

    public final void b() {
        if (this.k != null) {
            gb3 gb3Var = this.k;
            if (!gb3Var.i.get()) {
                try {
                    Thread.sleep(100L);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
            y93.a(gb3Var.g, gb3Var.h);
            try {
                gb3Var.d.signalEndOfInputStream();
            } catch (RuntimeException e) {
                log.c("DefaultCodec", "MediaCodec error", e);
                throw gb3Var.b(e);
            }
        }
    }
}
