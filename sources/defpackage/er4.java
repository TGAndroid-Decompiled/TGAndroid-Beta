package defpackage;

import java.util.List;
public final class er4 implements cb4 {
    public final v68 a = new v68(4);
    public final v68 b = new v68(9);
    public final v68 c = new v68(11);
    public final v68 d = new v68();
    public final n3a e;
    public eb4 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public i50 o;
    public vqc p;

    public er4() {
        ?? x43Var = new x43(new pr3());
        x43Var.b = -9223372036854775807L;
        x43Var.c = new long[0];
        x43Var.d = new long[0];
        this.e = x43Var;
        this.g = (byte) 1;
    }

    @Override
    public final int b(defpackage.db4 r34, defpackage.e31 r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.er4.b(db4, e31):int");
    }

    @Override
    public final boolean c(db4 db4Var) {
        v68 v68Var = this.a;
        yd3 yd3Var = (yd3) db4Var;
        yd3Var.f(v68Var.a, 0, 3, false);
        v68Var.N(0);
        if (v68Var.D() == 4607062) {
            yd3Var.f(v68Var.a, 0, 2, false);
            v68Var.N(0);
            if ((v68Var.H() & 250) == 0) {
                yd3Var.f(v68Var.a, 0, 4, false);
                v68Var.N(0);
                int m = v68Var.m();
                yd3Var.f = 0;
                yd3Var.a(m, false);
                yd3Var.f(v68Var.a, 0, 4, false);
                v68Var.N(0);
                if (v68Var.m() == 0) {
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
        zu5 zu5Var = bv5.b;
        return li9.e;
    }

    @Override
    public final void f(eb4 eb4Var) {
        this.f = eb4Var;
    }

    public final v68 g(yd3 yd3Var) {
        int i = this.l;
        v68 v68Var = this.d;
        byte[] bArr = v68Var.a;
        if (i > bArr.length) {
            v68Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            v68Var.N(0);
        }
        v68Var.M(this.l);
        yd3Var.d(v68Var.a, 0, this.l, false);
        return v68Var;
    }

    @Override
    public final cb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
