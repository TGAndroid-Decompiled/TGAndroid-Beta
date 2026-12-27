package defpackage;

import java.util.ArrayList;
import java.util.List;
public final class oyb implements mf4 {
    public final uyb a;
    public final cx4 b;
    public final ArrayList c;
    public z5e f;
    public of4 g;
    public r16 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = ghe.b;
    public final te8 d = new te8();

    public oyb(uyb uybVar, cx4 cx4Var) {
        cx4 cx4Var2;
        this.a = uybVar;
        if (cx4Var != null) {
            bx4 a = cx4Var.a();
            a.s = vt7.n("application/x-media3-cues");
            a.k = cx4Var.t;
            a.T = uybVar.w();
            cx4Var2 = new cx4(a);
        } else {
            cx4Var2 = null;
        }
        this.b = cx4Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = ghe.c;
        this.l = -9223372036854775807L;
    }

    @Override
    public final int b(defpackage.nf4 r20, defpackage.q41 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oyb.b(nf4, q41):int");
    }

    @Override
    public final boolean c(nf4 nf4Var) {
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
        i4h.q(z);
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
        vv4 vv4Var = t06.b;
        return tq9.e;
    }

    @Override
    public final void f(of4 of4Var) {
        boolean z;
        if (this.j == 0) {
            z = true;
        } else {
            z = false;
        }
        i4h.q(z);
        this.g = of4Var;
        z5e E0 = of4Var.E0(0, 3);
        this.f = E0;
        cx4 cx4Var = this.b;
        if (cx4Var != null) {
            E0.g(cx4Var);
            of4Var.S();
            r16 r16Var = new r16(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = r16Var;
            of4Var.F0(r16Var);
        }
        this.j = (byte) 1;
    }

    public final void g(nyb nybVar) {
        this.f.getClass();
        byte[] bArr = nybVar.b;
        int length = bArr.length;
        int length2 = bArr.length;
        te8 te8Var = this.d;
        te8Var.L(length2, bArr);
        this.f.e(length, te8Var);
        this.f.a(nybVar.a, 1, length, 0, null);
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
    public final mf4 a() {
        return this;
    }
}
