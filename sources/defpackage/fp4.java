package defpackage;

import java.util.List;
public final class fp4 implements k94 {
    public final j28 a = new j28(4);
    public final j28 b = new j28(9);
    public final j28 c = new j28(11);
    public final j28 d = new j28();
    public final dz9 e;
    public m94 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public j40 o;
    public ilc p;

    public fp4() {
        ?? i33Var = new i33(new vp3());
        i33Var.b = -9223372036854775807L;
        i33Var.c = new long[0];
        i33Var.d = new long[0];
        this.e = i33Var;
        this.g = (byte) 1;
    }

    @Override
    public final int b(defpackage.l94 r34, defpackage.h21 r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fp4.b(l94, h21):int");
    }

    @Override
    public final boolean c(l94 l94Var) {
        j28 j28Var = this.a;
        ic3 ic3Var = (ic3) l94Var;
        ic3Var.d(j28Var.a, 0, 3, false);
        j28Var.N(0);
        if (j28Var.D() == 4607062) {
            ic3Var.d(j28Var.a, 0, 2, false);
            j28Var.N(0);
            if ((j28Var.H() & 250) == 0) {
                ic3Var.d(j28Var.a, 0, 4, false);
                j28Var.N(0);
                int m = j28Var.m();
                ic3Var.f = 0;
                ic3Var.a(m, false);
                ic3Var.d(j28Var.a, 0, 4, false);
                j28Var.N(0);
                if (j28Var.m() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        if (j == 0) {
            this.g = (byte) 1;
            this.h = false;
        } else {
            this.g = (byte) 3;
        }
        this.j = 0;
    }

    @Override
    public final List e() {
        mr5 mr5Var = or5.b;
        return zd9.e;
    }

    @Override
    public final void f(m94 m94Var) {
        this.f = m94Var;
    }

    public final j28 g(ic3 ic3Var) {
        int i = this.l;
        j28 j28Var = this.d;
        byte[] bArr = j28Var.a;
        if (i > bArr.length) {
            j28Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            j28Var.N(0);
        }
        j28Var.M(this.l);
        ic3Var.c(j28Var.a, 0, this.l, false);
        return j28Var;
    }

    @Override
    public final k94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
