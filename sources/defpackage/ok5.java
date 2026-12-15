package defpackage;
public final class ok5 implements by3 {
    public final m8a a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public dcc j;
    public nk5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final kq7 d = new kq7(7);
    public final kq7 e = new kq7(8);
    public final kq7 f = new kq7(6);
    public long m = -9223372036854775807L;
    public final s68 o = new s68();

    public ok5(m8a m8aVar, boolean z, boolean z2) {
        this.a = m8aVar;
        this.b = z;
        this.c = z2;
    }

    public final void a(int r26, int r27, long r28, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ok5.a(int, int, long, long):void");
    }

    @Override
    public final void b(s68 s68Var) {
        int i;
        int i2;
        this.j.getClass();
        String str = nmc.a;
        int i3 = s68Var.b;
        int i4 = s68Var.c;
        byte[] bArr = s68Var.a;
        this.g += s68Var.a();
        this.j.e(s68Var.a(), s68Var);
        while (true) {
            int b = tqd.b(bArr, i3, i4, this.h);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ok5.c(int, int, byte[]):void");
    }

    @Override
    public final void d() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        tqd.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        nk5 nk5Var = this.k;
        if (nk5Var != null) {
            nk5Var.k = false;
            nk5Var.o = false;
            mk5 mk5Var = nk5Var.n;
            mk5Var.b = false;
            mk5Var.a = false;
        }
    }

    @Override
    public final void f() {
        this.j.getClass();
        String str = nmc.a;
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
    public final void h(db4 db4Var, tgc tgcVar) {
        tgcVar.a();
        tgcVar.b();
        this.i = tgcVar.e;
        tgcVar.b();
        dcc m0 = db4Var.m0(tgcVar.d, 2);
        this.j = m0;
        this.k = new nk5(m0, this.b, this.c);
        this.a.b(db4Var, tgcVar);
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        nk5 nk5Var = this.k;
        boolean z = this.n;
        nk5Var.i = i;
        nk5Var.l = j2;
        nk5Var.j = j;
        nk5Var.s = z;
        if (!nk5Var.b || i != 1) {
            if (nk5Var.c) {
                if (i != 5 && i != 1 && i != 2) {
                    return;
                }
            } else {
                return;
            }
        }
        mk5 mk5Var = nk5Var.m;
        nk5Var.m = nk5Var.n;
        nk5Var.n = mk5Var;
        mk5Var.b = false;
        mk5Var.a = false;
        nk5Var.h = 0;
        nk5Var.k = true;
    }

    @Override
    public final void e() {
    }
}
