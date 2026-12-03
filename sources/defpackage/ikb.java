package defpackage;

import java.util.ArrayList;
import java.util.List;
public final class ikb implements ea4 {
    public final nkb a;
    public final cr4 b;
    public final ArrayList c;
    public u7c f;
    public ga4 g;
    public et5 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = gic.b;
    public final c38 d = new c38();

    public ikb(nkb nkbVar, cr4 cr4Var) {
        cr4 cr4Var2;
        this.a = nkbVar;
        if (cr4Var != null) {
            br4 a = cr4Var.a();
            a.s = ik7.n("application/x-media3-cues");
            a.k = cr4Var.t;
            a.T = nkbVar.K();
            cr4Var2 = new cr4(a);
        } else {
            cr4Var2 = null;
        }
        this.b = cr4Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = gic.c;
        this.l = -9223372036854775807L;
    }

    @Override
    public final int b(defpackage.fa4 r20, defpackage.t21 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ikb.b(fa4, t21):int");
    }

    @Override
    public final boolean c(fa4 fa4Var) {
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
        v2f.p(z);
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
        gs5 gs5Var = is5.b;
        return se9.e;
    }

    @Override
    public final void f(ga4 ga4Var) {
        boolean z;
        if (this.j == 0) {
            z = true;
        } else {
            z = false;
        }
        v2f.p(z);
        this.g = ga4Var;
        u7c e0 = ga4Var.e0(0, 3);
        this.f = e0;
        cr4 cr4Var = this.b;
        if (cr4Var != null) {
            e0.g(cr4Var);
            ga4Var.B();
            et5 et5Var = new et5(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = et5Var;
            ga4Var.m0(et5Var);
        }
        this.j = (byte) 1;
    }

    public final void g(hkb hkbVar) {
        this.f.getClass();
        byte[] bArr = hkbVar.b;
        int length = bArr.length;
        int length2 = bArr.length;
        c38 c38Var = this.d;
        c38Var.L(length2, bArr);
        this.f.e(length, c38Var);
        this.f.a(hkbVar.a, 1, length, 0, null);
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
    public final ea4 a() {
        return this;
    }
}
