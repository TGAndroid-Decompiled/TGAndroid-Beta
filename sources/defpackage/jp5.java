package defpackage;
public final class jp5 implements x04 {
    public final jga a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public rkc j;
    public ip5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final rw7 d = new rw7(7);
    public final rw7 e = new rw7(8);
    public final rw7 f = new rw7(6);
    public long m = -9223372036854775807L;
    public final jd8 o = new jd8();

    public jp5(jga jgaVar, boolean z, boolean z2) {
        this.a = jgaVar;
        this.b = z;
        this.c = z2;
    }

    public final void a(int r26, int r27, long r28, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jp5.a(int, int, long, long):void");
    }

    @Override
    public final void b(jd8 jd8Var) {
        int i;
        int i2;
        this.j.getClass();
        String str = ovc.a;
        int i3 = jd8Var.b;
        int i4 = jd8Var.c;
        byte[] bArr = jd8Var.a;
        this.g += jd8Var.a();
        this.j.e(jd8Var.a(), jd8Var);
        while (true) {
            int b = h1e.b(bArr, i3, i4, this.h);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jp5.c(int, int, byte[]):void");
    }

    @Override
    public final void d() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        h1e.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        ip5 ip5Var = this.k;
        if (ip5Var != null) {
            ip5Var.k = false;
            ip5Var.o = false;
            hp5 hp5Var = ip5Var.n;
            hp5Var.b = false;
            hp5Var.a = false;
        }
    }

    @Override
    public final void f() {
        this.j.getClass();
        String str = ovc.a;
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
    public final void h(re4 re4Var, mpc mpcVar) {
        mpcVar.a();
        mpcVar.b();
        this.i = mpcVar.e;
        mpcVar.b();
        rkc I1 = re4Var.I1(mpcVar.d, 2);
        this.j = I1;
        this.k = new ip5(I1, this.b, this.c);
        this.a.b(re4Var, mpcVar);
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        ip5 ip5Var = this.k;
        boolean z = this.n;
        ip5Var.i = i;
        ip5Var.l = j2;
        ip5Var.j = j;
        ip5Var.s = z;
        if (!ip5Var.b || i != 1) {
            if (ip5Var.c) {
                if (i != 5 && i != 1 && i != 2) {
                    return;
                }
            } else {
                return;
            }
        }
        hp5 hp5Var = ip5Var.m;
        ip5Var.m = ip5Var.n;
        ip5Var.n = hp5Var;
        hp5Var.b = false;
        hp5Var.a = false;
        ip5Var.h = 0;
        ip5Var.k = true;
    }

    @Override
    public final void e() {
    }
}
