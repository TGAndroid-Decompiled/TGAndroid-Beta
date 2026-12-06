package defpackage;

import java.util.ArrayList;
import java.util.List;
public final class emb implements ia4 {
    public final jmb a;
    public final or4 b;
    public final ArrayList c;
    public p9c f;
    public ka4 g;
    public ut5 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = dkc.b;
    public final r48 d = new r48();

    public emb(jmb jmbVar, or4 or4Var) {
        or4 or4Var2;
        this.a = jmbVar;
        if (or4Var != null) {
            nr4 a = or4Var.a();
            a.s = al7.n("application/x-media3-cues");
            a.k = or4Var.t;
            a.T = jmbVar.u();
            or4Var2 = new or4(a);
        } else {
            or4Var2 = null;
        }
        this.b = or4Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = dkc.c;
        this.l = -9223372036854775807L;
    }

    @Override
    public final int b(defpackage.ja4 r20, defpackage.z21 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.emb.b(ja4, z21):int");
    }

    @Override
    public final boolean c(ja4 ja4Var) {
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
        u4f.p(z);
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
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    @Override
    public final void f(ka4 ka4Var) {
        boolean z;
        if (this.j == 0) {
            z = true;
        } else {
            z = false;
        }
        u4f.p(z);
        this.g = ka4Var;
        p9c a0 = ka4Var.a0(0, 3);
        this.f = a0;
        or4 or4Var = this.b;
        if (or4Var != null) {
            a0.g(or4Var);
            ka4Var.B();
            ut5 ut5Var = new ut5(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = ut5Var;
            ka4Var.l0(ut5Var);
        }
        this.j = (byte) 1;
    }

    public final void g(dmb dmbVar) {
        this.f.getClass();
        byte[] bArr = dmbVar.b;
        int length = bArr.length;
        int length2 = bArr.length;
        r48 r48Var = this.d;
        r48Var.L(length2, bArr);
        this.f.e(length, r48Var);
        this.f.a(dmbVar.a, 1, length, 0, null);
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
    public final ia4 a() {
        return this;
    }
}
