package defpackage;
public final class ai5 implements ex3 {
    public final z4a a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public v7c j;
    public zh5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final ao7 d = new ao7(7);
    public final ao7 e = new ao7(8);
    public final ao7 f = new ao7(6);
    public long m = -9223372036854775807L;
    public final d38 o = new d38();

    public ai5(z4a z4aVar, boolean z, boolean z2) {
        this.a = z4aVar;
        this.b = z;
        this.c = z2;
    }

    public final void a(int r26, int r27, long r28, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ai5.a(int, int, long, long):void");
    }

    @Override
    public final void b(d38 d38Var) {
        int i;
        int i2;
        this.j.getClass();
        String str = hic.a;
        int i3 = d38Var.b;
        int i4 = d38Var.c;
        byte[] bArr = d38Var.a;
        this.g += d38Var.a();
        this.j.e(d38Var.a(), d38Var);
        while (true) {
            int b = kmd.b(bArr, i3, i4, this.h);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ai5.c(int, int, byte[]):void");
    }

    @Override
    public final void d() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        kmd.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        zh5 zh5Var = this.k;
        if (zh5Var != null) {
            zh5Var.k = false;
            zh5Var.o = false;
            yh5 yh5Var = zh5Var.n;
            yh5Var.b = false;
            yh5Var.a = false;
        }
    }

    @Override
    public final void f() {
        this.j.getClass();
        String str = hic.a;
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
    public final void h(ha4 ha4Var, jcc jccVar) {
        jccVar.a();
        jccVar.b();
        this.i = jccVar.e;
        jccVar.b();
        v7c e0 = ha4Var.e0(jccVar.d, 2);
        this.j = e0;
        this.k = new zh5(e0, this.b, this.c);
        this.a.b(ha4Var, jccVar);
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        zh5 zh5Var = this.k;
        boolean z = this.n;
        zh5Var.i = i;
        zh5Var.l = j2;
        zh5Var.j = j;
        zh5Var.s = z;
        if (!zh5Var.b || i != 1) {
            if (zh5Var.c) {
                if (i != 5 && i != 1 && i != 2) {
                    return;
                }
            } else {
                return;
            }
        }
        yh5 yh5Var = zh5Var.m;
        zh5Var.m = zh5Var.n;
        zh5Var.n = yh5Var;
        yh5Var.b = false;
        yh5Var.a = false;
        zh5Var.h = 0;
        zh5Var.k = true;
    }

    @Override
    public final void e() {
    }
}
