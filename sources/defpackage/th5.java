package defpackage;
public final class th5 implements hx3 {
    public final q3a a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public m8f j;
    public sh5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final un7 d = new un7(7);
    public final un7 e = new un7(8);
    public final un7 f = new un7(6);
    public long m = -9223372036854775807L;
    public final h48 o = new h48();

    public th5(q3a q3aVar, boolean z, boolean z2) {
        this.a = q3aVar;
        this.b = z;
        this.c = z2;
    }

    public final void a(int r26, int r27, long r28, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.th5.a(int, int, long, long):void");
    }

    public final void b(int r17, int r18, byte[] r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.th5.b(int, int, byte[]):void");
    }

    @Override
    public final void c(h48 h48Var) {
        int i;
        int i2;
        this.j.getClass();
        String str = pjf.a;
        int i3 = h48Var.b;
        int i4 = h48Var.c;
        byte[] bArr = h48Var.a;
        this.g += h48Var.a();
        this.j.e(h48Var.a(), h48Var);
        while (true) {
            int b = jpg.b(bArr, i3, i4, this.h);
            if (b == i4) {
                b(i3, i4, bArr);
                return;
            }
            int i5 = bArr[b + 3] & 31;
            if (b > 0 && bArr[b - 1] == 0) {
                b--;
                i = 4;
            } else {
                i = 3;
            }
            int i6 = b;
            int i7 = i;
            int i8 = i6 - i3;
            if (i8 > 0) {
                b(i3, i6, bArr);
            }
            int i9 = i4 - i6;
            long j = this.g - i9;
            if (i8 < 0) {
                i2 = -i8;
            } else {
                i2 = 0;
            }
            a(i9, i2, j, this.m);
            i(j, i5, this.m);
            i3 = i6 + i7;
        }
    }

    @Override
    public final void d() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        jpg.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        sh5 sh5Var = this.k;
        if (sh5Var != null) {
            sh5Var.k = false;
            sh5Var.o = false;
            rh5 rh5Var = sh5Var.n;
            rh5Var.b = false;
            rh5Var.a = false;
        }
    }

    @Override
    public final void f() {
        this.j.getClass();
        String str = pjf.a;
        this.a.d.d(0);
        a(0, 0, this.g, this.m);
        i(this.g, 9, this.m);
        a(0, 0, this.g, this.m);
    }

    @Override
    public final void g(int i, long j) {
        boolean z;
        this.m = j;
        boolean z2 = this.n;
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.n = z2 | z;
    }

    @Override
    public final void h(y94 y94Var, mdf mdfVar) {
        mdfVar.a();
        mdfVar.b();
        this.i = mdfVar.e;
        mdfVar.b();
        m8f D1 = y94Var.D1(mdfVar.d, 2);
        this.j = D1;
        this.k = new sh5(D1, this.b, this.c);
        this.a.b(y94Var, mdfVar);
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        sh5 sh5Var = this.k;
        boolean z = this.n;
        sh5Var.i = i;
        sh5Var.l = j2;
        sh5Var.j = j;
        sh5Var.s = z;
        if (!sh5Var.b || i != 1) {
            if (sh5Var.c) {
                if (i != 5 && i != 1 && i != 2) {
                    return;
                }
            } else {
                return;
            }
        }
        rh5 rh5Var = sh5Var.m;
        sh5Var.m = sh5Var.n;
        sh5Var.n = rh5Var;
        rh5Var.b = false;
        rh5Var.a = false;
        sh5Var.h = 0;
        sh5Var.k = true;
    }

    @Override
    public final void e() {
    }
}
