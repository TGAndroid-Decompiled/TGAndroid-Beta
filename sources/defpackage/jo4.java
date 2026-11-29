package defpackage;

import java.util.List;
public final class jo4 implements h94 {
    public final n08 a = new n08(4);
    public final n08 b = new n08(9);
    public final n08 c = new n08(11);
    public final n08 d = new n08();
    public final fx9 e;
    public j94 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public z40 o;
    public jjc p;

    public jo4() {
        ?? k33Var = new k33(new wp3());
        k33Var.b = -9223372036854775807L;
        k33Var.c = new long[0];
        k33Var.d = new long[0];
        this.e = k33Var;
        this.g = (byte) 1;
    }

    @Override
    public final int b(defpackage.i94 r34, defpackage.v21 r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jo4.b(i94, v21):int");
    }

    @Override
    public final boolean c(i94 i94Var) {
        n08 n08Var = this.a;
        kc3 kc3Var = (kc3) i94Var;
        kc3Var.d(n08Var.a, 0, 3, false);
        n08Var.N(0);
        if (n08Var.D() == 4607062) {
            kc3Var.d(n08Var.a, 0, 2, false);
            n08Var.N(0);
            if ((n08Var.H() & 250) == 0) {
                kc3Var.d(n08Var.a, 0, 4, false);
                n08Var.N(0);
                int m = n08Var.m();
                kc3Var.f = 0;
                kc3Var.a(m, false);
                kc3Var.d(n08Var.a, 0, 4, false);
                n08Var.N(0);
                if (n08Var.m() == 0) {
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
        iq5 iq5Var = kq5.b;
        return bc9.e;
    }

    @Override
    public final void f(j94 j94Var) {
        this.f = j94Var;
    }

    public final n08 g(kc3 kc3Var) {
        int i = this.l;
        n08 n08Var = this.d;
        byte[] bArr = n08Var.a;
        if (i > bArr.length) {
            n08Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            n08Var.N(0);
        }
        n08Var.M(this.l);
        kc3Var.c(n08Var.a, 0, this.l, false);
        return n08Var;
    }

    @Override
    public final h94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
