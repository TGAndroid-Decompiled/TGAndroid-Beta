package defpackage;
public final class sj5 implements nx3 {
    public final l7a a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public jac j;
    public rj5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final yp7 d = new yp7(7);
    public final yp7 e = new yp7(8);
    public final yp7 f = new yp7(6);
    public long m = -9223372036854775807L;
    public final z58 o = new z58();

    public sj5(l7a l7aVar, boolean z, boolean z2) {
        this.a = l7aVar;
        this.b = z;
        this.c = z2;
    }

    public final void a(int r26, int r27, long r28, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sj5.a(int, int, long, long):void");
    }

    @Override
    public final void b(z58 z58Var) {
        int i;
        int i2;
        this.j.getClass();
        String str = wkc.a;
        int i3 = z58Var.b;
        int i4 = z58Var.c;
        byte[] bArr = z58Var.a;
        this.g += z58Var.a();
        this.j.e(z58Var.a(), z58Var);
        while (true) {
            int b = yod.b(bArr, i3, i4, this.h);
            if (b == i4) {
                c(i3, i4, bArr);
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
                c(i3, i6, bArr);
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

    public final void c(int r17, int r18, byte[] r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sj5.c(int, int, byte[]):void");
    }

    @Override
    public final void d() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        yod.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        rj5 rj5Var = this.k;
        if (rj5Var != null) {
            rj5Var.k = false;
            rj5Var.o = false;
            qj5 qj5Var = rj5Var.n;
            qj5Var.b = false;
            qj5Var.a = false;
        }
    }

    @Override
    public final void f() {
        this.j.getClass();
        String str = wkc.a;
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
    public final void h(oa4 oa4Var, yec yecVar) {
        yecVar.a();
        yecVar.b();
        this.i = yecVar.e;
        yecVar.b();
        jac m0 = oa4Var.m0(yecVar.d, 2);
        this.j = m0;
        this.k = new rj5(m0, this.b, this.c);
        this.a.b(oa4Var, yecVar);
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        rj5 rj5Var = this.k;
        boolean z = this.n;
        rj5Var.i = i;
        rj5Var.l = j2;
        rj5Var.j = j;
        rj5Var.s = z;
        if (!rj5Var.b || i != 1) {
            if (rj5Var.c) {
                if (i != 5 && i != 1 && i != 2) {
                    return;
                }
            } else {
                return;
            }
        }
        qj5 qj5Var = rj5Var.m;
        rj5Var.m = rj5Var.n;
        rj5Var.n = qj5Var;
        qj5Var.b = false;
        qj5Var.a = false;
        rj5Var.h = 0;
        rj5Var.k = true;
    }

    @Override
    public final void e() {
    }
}
