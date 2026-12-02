package defpackage;

import java.util.ArrayList;
import java.util.List;
public final class jkb implements fa4 {
    public final okb a;
    public final dr4 b;
    public final ArrayList c;
    public v7c f;
    public ha4 g;
    public ft5 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = hic.b;
    public final d38 d = new d38();

    public jkb(okb okbVar, dr4 dr4Var) {
        dr4 dr4Var2;
        this.a = okbVar;
        if (dr4Var != null) {
            cr4 a = dr4Var.a();
            a.s = jk7.n("application/x-media3-cues");
            a.k = dr4Var.t;
            a.T = okbVar.K();
            dr4Var2 = new dr4(a);
        } else {
            dr4Var2 = null;
        }
        this.b = dr4Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = hic.c;
        this.l = -9223372036854775807L;
    }

    @Override
    public final int b(defpackage.ga4 r20, defpackage.t21 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jkb.b(ga4, t21):int");
    }

    @Override
    public final boolean c(ga4 ga4Var) {
        return true;
    }

    @Override
    public final void d(long j, long j2) {
        boolean z;
        byte b = this.j;
        byte b2 = 1;
        if (b != 0 && b != 5) {
            z = true;
        } else {
            z = false;
        }
        w2f.p(z);
        this.l = j2;
        byte b3 = this.j;
        if (b3 == 2) {
            this.j = (byte) 1;
        } else {
            b2 = b3;
        }
        if (b2 == 4) {
            this.j = (byte) 3;
        }
    }

    @Override
    public final List e() {
        hs5 hs5Var = js5.b;
        return te9.e;
    }

    @Override
    public final void f(ha4 ha4Var) {
        boolean z;
        if (this.j == 0) {
            z = true;
        } else {
            z = false;
        }
        w2f.p(z);
        this.g = ha4Var;
        v7c e0 = ha4Var.e0(0, 3);
        this.f = e0;
        dr4 dr4Var = this.b;
        if (dr4Var != null) {
            e0.g(dr4Var);
            ha4Var.B();
            ft5 ft5Var = new ft5(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = ft5Var;
            ha4Var.m0(ft5Var);
        }
        this.j = (byte) 1;
    }

    public final void g(ikb ikbVar) {
        this.f.getClass();
        byte[] bArr = ikbVar.b;
        int length = bArr.length;
        int length2 = bArr.length;
        d38 d38Var = this.d;
        d38Var.L(length2, bArr);
        this.f.e(length, d38Var);
        this.f.a(ikbVar.a, 1, length, 0, null);
    }

    @Override
    public final void release() {
        if (this.j == 5) {
            return;
        }
        this.a.reset();
        this.j = (byte) 5;
    }

    @Override
    public final fa4 a() {
        return this;
    }
}
