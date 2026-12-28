package defpackage;
public final class tk5 implements yy3 {
    public final w7a a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public axe j;
    public sk5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final uq7 d = new uq7(7);
    public final uq7 e = new uq7(8);
    public final uq7 f = new uq7(6);
    public long m = -9223372036854775807L;
    public final z68 o = new z68();

    public tk5(w7a w7aVar, boolean z, boolean z2) {
        this.a = w7aVar;
        this.b = z;
        this.c = z2;
    }

    public final void a(int r26, int r27, long r28, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tk5.a(int, int, long, long):void");
    }

    public final void b(int r17, int r18, byte[] r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tk5.b(int, int, byte[]):void");
    }

    public final void c(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        sk5 sk5Var = this.k;
        boolean z = this.n;
        sk5Var.i = i;
        sk5Var.l = j2;
        sk5Var.j = j;
        sk5Var.s = z;
        if (!sk5Var.b || i != 1) {
            if (sk5Var.c) {
                if (i != 5 && i != 1 && i != 2) {
                    return;
                }
            } else {
                return;
            }
        }
        rk5 rk5Var = sk5Var.m;
        sk5Var.m = sk5Var.n;
        sk5Var.n = rk5Var;
        rk5Var.b = false;
        rk5Var.a = false;
        sk5Var.h = 0;
        sk5Var.k = true;
    }

    @Override
    public final void e(z68 z68Var) {
        int i;
        int i2;
        this.j.getClass();
        String str = t7f.a;
        int i3 = z68Var.b;
        int i4 = z68Var.c;
        byte[] bArr = z68Var.a;
        this.g += z68Var.a();
        this.j.e(z68Var.a(), z68Var);
        while (true) {
            int b = aeg.b(bArr, i3, i4, this.h);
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
            c(j, i5, this.m);
            i3 = i6 + i7;
        }
    }

    @Override
    public final void g() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        aeg.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        sk5 sk5Var = this.k;
        if (sk5Var != null) {
            sk5Var.k = false;
            sk5Var.o = false;
            rk5 rk5Var = sk5Var.n;
            rk5Var.b = false;
            rk5Var.a = false;
        }
    }

    @Override
    public final void i() {
        this.j.getClass();
        String str = t7f.a;
        this.a.d.d(0);
        a(0, 0, this.g, this.m);
        c(this.g, 9, this.m);
        a(0, 0, this.g, this.m);
    }

    @Override
    public final void j(int i, long j) {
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
    public final void k(yb4 yb4Var, o1f o1fVar) {
        o1fVar.a();
        o1fVar.b();
        this.i = o1fVar.e;
        o1fVar.b();
        axe X0 = yb4Var.X0(o1fVar.d, 2);
        this.j = X0;
        this.k = new sk5(X0, this.b, this.c);
        this.a.b(yb4Var, o1fVar);
    }

    @Override
    public final void h() {
    }
}
