package defpackage;

import java.util.List;
public final class eo4 implements n84 {
    public final b08 a = new b08(4);
    public final b08 b = new b08(9);
    public final b08 c = new b08(11);
    public final b08 d = new b08();
    public final xw9 e;
    public p84 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public z30 o;
    public yic p;

    public eo4() {
        ?? n23Var = new n23(new zo3());
        n23Var.b = -9223372036854775807L;
        n23Var.c = new long[0];
        n23Var.d = new long[0];
        this.e = n23Var;
        this.g = (byte) 1;
    }

    @Override
    public final int b(defpackage.o84 r34, defpackage.w11 r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eo4.b(o84, w11):int");
    }

    @Override
    public final boolean c(o84 o84Var) {
        b08 b08Var = this.a;
        lb3 lb3Var = (lb3) o84Var;
        lb3Var.d(b08Var.a, 0, 3, false);
        b08Var.N(0);
        if (b08Var.D() == 4607062) {
            lb3Var.d(b08Var.a, 0, 2, false);
            b08Var.N(0);
            if ((b08Var.H() & 250) == 0) {
                lb3Var.d(b08Var.a, 0, 4, false);
                b08Var.N(0);
                int m = b08Var.m();
                lb3Var.f = 0;
                lb3Var.a(m, false);
                lb3Var.d(b08Var.a, 0, 4, false);
                b08Var.N(0);
                if (b08Var.m() == 0) {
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
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    @Override
    public final void f(p84 p84Var) {
        this.f = p84Var;
    }

    public final b08 g(lb3 lb3Var) {
        int i = this.l;
        b08 b08Var = this.d;
        byte[] bArr = b08Var.a;
        if (i > bArr.length) {
            b08Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            b08Var.N(0);
        }
        b08Var.M(this.l);
        lb3Var.c(b08Var.a, 0, this.l, false);
        return b08Var;
    }

    @Override
    public final n84 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
