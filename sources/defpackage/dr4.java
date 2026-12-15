package defpackage;

import java.util.List;
public final class dr4 implements bb4 {
    public final s68 a = new s68(4);
    public final s68 b = new s68(9);
    public final s68 c = new s68(11);
    public final s68 d = new s68();
    public final k3a e;
    public db4 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public i50 o;
    public rqc p;

    public dr4() {
        ?? x43Var = new x43(new or3());
        x43Var.b = -9223372036854775807L;
        x43Var.c = new long[0];
        x43Var.d = new long[0];
        this.e = x43Var;
        this.g = (byte) 1;
    }

    @Override
    public final int b(defpackage.cb4 r34, defpackage.e31 r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dr4.b(cb4, e31):int");
    }

    @Override
    public final boolean c(cb4 cb4Var) {
        s68 s68Var = this.a;
        yd3 yd3Var = (yd3) cb4Var;
        yd3Var.f(s68Var.a, 0, 3, false);
        s68Var.N(0);
        if (s68Var.D() == 4607062) {
            yd3Var.f(s68Var.a, 0, 2, false);
            s68Var.N(0);
            if ((s68Var.H() & 250) == 0) {
                yd3Var.f(s68Var.a, 0, 4, false);
                s68Var.N(0);
                int m = s68Var.m();
                yd3Var.f = 0;
                yd3Var.a(m, false);
                yd3Var.f(s68Var.a, 0, 4, false);
                s68Var.N(0);
                if (s68Var.m() == 0) {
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
        wu5 wu5Var = yu5.b;
        return ii9.e;
    }

    @Override
    public final void f(db4 db4Var) {
        this.f = db4Var;
    }

    public final s68 g(yd3 yd3Var) {
        int i = this.l;
        s68 s68Var = this.d;
        byte[] bArr = s68Var.a;
        if (i > bArr.length) {
            s68Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            s68Var.N(0);
        }
        s68Var.M(this.l);
        yd3Var.d(s68Var.a, 0, this.l, false);
        return s68Var;
    }

    @Override
    public final bb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
