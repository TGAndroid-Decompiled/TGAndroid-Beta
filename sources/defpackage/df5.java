package defpackage;
public final class df5 implements jv3 {
    public final z1a a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public o4c j;
    public cf5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final il7 d = new il7(7);
    public final il7 e = new il7(8);
    public final il7 f = new il7(6);
    public long m = -9223372036854775807L;
    public final b08 o = new b08();

    public df5(z1a z1aVar, boolean z, boolean z2) {
        this.a = z1aVar;
        this.b = z;
        this.c = z2;
    }

    public final void a(int r26, int r27, long r28, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.df5.a(int, int, long, long):void");
    }

    @Override
    public final void b(b08 b08Var) {
        int i;
        int i2;
        this.j.getClass();
        String str = xec.a;
        int i3 = b08Var.b;
        int i4 = b08Var.c;
        byte[] bArr = b08Var.a;
        this.g += b08Var.a();
        this.j.e(b08Var.a(), b08Var);
        while (true) {
            int b = oid.b(bArr, i3, i4, this.h);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.df5.c(int, int, byte[]):void");
    }

    @Override
    public final void d() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        oid.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        cf5 cf5Var = this.k;
        if (cf5Var != null) {
            cf5Var.k = false;
            cf5Var.o = false;
            bf5 bf5Var = cf5Var.n;
            bf5Var.b = false;
            bf5Var.a = false;
        }
    }

    @Override
    public final void f() {
        this.j.getClass();
        String str = xec.a;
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
    public final void h(p84 p84Var, b9c b9cVar) {
        b9cVar.a();
        b9cVar.b();
        this.i = b9cVar.e;
        b9cVar.b();
        o4c e0 = p84Var.e0(b9cVar.d, 2);
        this.j = e0;
        this.k = new cf5(e0, this.b, this.c);
        this.a.b(p84Var, b9cVar);
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        cf5 cf5Var = this.k;
        boolean z = this.n;
        cf5Var.i = i;
        cf5Var.l = j2;
        cf5Var.j = j;
        cf5Var.s = z;
        if (!cf5Var.b || i != 1) {
            if (cf5Var.c) {
                if (i != 5 && i != 1 && i != 2) {
                    return;
                }
            } else {
                return;
            }
        }
        bf5 bf5Var = cf5Var.m;
        cf5Var.m = cf5Var.n;
        cf5Var.n = bf5Var;
        bf5Var.b = false;
        bf5Var.a = false;
        cf5Var.h = 0;
        cf5Var.k = true;
    }

    @Override
    public final void e() {
    }
}
