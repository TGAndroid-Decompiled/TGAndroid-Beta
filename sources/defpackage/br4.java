package defpackage;

import java.util.List;
public final class br4 implements za4 {
    public final p68 a = new p68(4);
    public final p68 b = new p68(9);
    public final p68 c = new p68(11);
    public final p68 d = new p68();
    public final h3a e;
    public bb4 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public i50 o;
    public jqc p;

    public br4() {
        ?? x43Var = new x43(new mr3());
        x43Var.b = -9223372036854775807L;
        x43Var.c = new long[0];
        x43Var.d = new long[0];
        this.e = x43Var;
        this.g = (byte) 1;
    }

    @Override
    public final int b(defpackage.ab4 r34, defpackage.e31 r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.br4.b(ab4, e31):int");
    }

    @Override
    public final boolean c(ab4 ab4Var) {
        p68 p68Var = this.a;
        yd3 yd3Var = (yd3) ab4Var;
        yd3Var.f(p68Var.a, 0, 3, false);
        p68Var.N(0);
        if (p68Var.D() == 4607062) {
            yd3Var.f(p68Var.a, 0, 2, false);
            p68Var.N(0);
            if ((p68Var.H() & 250) == 0) {
                yd3Var.f(p68Var.a, 0, 4, false);
                p68Var.N(0);
                int m = p68Var.m();
                yd3Var.f = 0;
                yd3Var.a(m, false);
                yd3Var.f(p68Var.a, 0, 4, false);
                p68Var.N(0);
                if (p68Var.m() == 0) {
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
        uu5 uu5Var = wu5.b;
        return fi9.e;
    }

    @Override
    public final void f(bb4 bb4Var) {
        this.f = bb4Var;
    }

    public final p68 g(yd3 yd3Var) {
        int i = this.l;
        p68 p68Var = this.d;
        byte[] bArr = p68Var.a;
        if (i > bArr.length) {
            p68Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            p68Var.N(0);
        }
        p68Var.M(this.l);
        yd3Var.d(p68Var.a, 0, this.l, false);
        return p68Var;
    }

    @Override
    public final za4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
