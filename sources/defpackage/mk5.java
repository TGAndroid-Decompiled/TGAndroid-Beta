package defpackage;
public final class mk5 implements zx3 {
    public final j8a a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public wbc j;
    public lk5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final hq7 d = new hq7(7);
    public final hq7 e = new hq7(8);
    public final hq7 f = new hq7(6);
    public long m = -9223372036854775807L;
    public final p68 o = new p68();

    public mk5(j8a j8aVar, boolean z, boolean z2) {
        this.a = j8aVar;
        this.b = z;
        this.c = z2;
    }

    public final void a(int r26, int r27, long r28, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk5.a(int, int, long, long):void");
    }

    @Override
    public final void b(p68 p68Var) {
        int i;
        int i2;
        this.j.getClass();
        String str = gmc.a;
        int i3 = p68Var.b;
        int i4 = p68Var.c;
        byte[] bArr = p68Var.a;
        this.g += p68Var.a();
        this.j.e(p68Var.a(), p68Var);
        while (true) {
            int b = jqd.b(bArr, i3, i4, this.h);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk5.c(int, int, byte[]):void");
    }

    @Override
    public final void d() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        jqd.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        lk5 lk5Var = this.k;
        if (lk5Var != null) {
            lk5Var.k = false;
            lk5Var.o = false;
            kk5 kk5Var = lk5Var.n;
            kk5Var.b = false;
            kk5Var.a = false;
        }
    }

    @Override
    public final void f() {
        this.j.getClass();
        String str = gmc.a;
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
    public final void h(bb4 bb4Var, mgc mgcVar) {
        mgcVar.a();
        mgcVar.b();
        this.i = mgcVar.e;
        mgcVar.b();
        wbc m0 = bb4Var.m0(mgcVar.d, 2);
        this.j = m0;
        this.k = new lk5(m0, this.b, this.c);
        this.a.b(bb4Var, mgcVar);
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        lk5 lk5Var = this.k;
        boolean z = this.n;
        lk5Var.i = i;
        lk5Var.l = j2;
        lk5Var.j = j;
        lk5Var.s = z;
        if (!lk5Var.b || i != 1) {
            if (lk5Var.c) {
                if (i != 5 && i != 1 && i != 2) {
                    return;
                }
            } else {
                return;
            }
        }
        kk5 kk5Var = lk5Var.m;
        lk5Var.m = lk5Var.n;
        lk5Var.n = kk5Var;
        kk5Var.b = false;
        kk5Var.a = false;
        lk5Var.h = 0;
        lk5Var.k = true;
    }

    @Override
    public final void e() {
    }
}
