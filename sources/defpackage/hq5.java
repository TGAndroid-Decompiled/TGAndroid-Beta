package defpackage;
public final class hq5 implements z14 {
    public final rha a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public z5e j;
    public gq5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final yx7 d = new yx7(7);
    public final yx7 e = new yx7(8);
    public final yx7 f = new yx7(6);
    public long m = -9223372036854775807L;
    public final te8 o = new te8();

    public hq5(rha rhaVar, boolean z, boolean z2) {
        this.a = rhaVar;
        this.b = z;
        this.c = z2;
    }

    @Override
    public final void a(te8 te8Var) {
        int i;
        int i2;
        this.j.getClass();
        String str = ghe.a;
        int i3 = te8Var.b;
        int i4 = te8Var.c;
        byte[] bArr = te8Var.a;
        this.g += te8Var.a();
        this.j.e(te8Var.a(), te8Var);
        while (true) {
            int b = rnf.b(bArr, i3, i4, this.h);
            if (b == i4) {
                h(i3, i4, bArr);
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
                h(i3, i6, bArr);
            }
            int i9 = i4 - i6;
            long j = this.g - i9;
            if (i8 < 0) {
                i2 = -i8;
            } else {
                i2 = 0;
            }
            b(i9, i2, j, this.m);
            i(j, i5, this.m);
            i3 = i6 + i7;
        }
    }

    public final void b(int r26, int r27, long r28, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hq5.b(int, int, long, long):void");
    }

    @Override
    public final void c() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        rnf.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        gq5 gq5Var = this.k;
        if (gq5Var != null) {
            gq5Var.k = false;
            gq5Var.o = false;
            fq5 fq5Var = gq5Var.n;
            fq5Var.b = false;
            fq5Var.a = false;
        }
    }

    @Override
    public final void e() {
        this.j.getClass();
        String str = ghe.a;
        this.a.d.d(0);
        b(0, 0, this.g, this.m);
        i(this.g, 9, this.m);
        b(0, 0, this.g, this.m);
    }

    @Override
    public final void f(int i, long j) {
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
    public final void g(of4 of4Var, vae vaeVar) {
        vaeVar.a();
        vaeVar.b();
        this.i = vaeVar.e;
        vaeVar.b();
        z5e E0 = of4Var.E0(vaeVar.d, 2);
        this.j = E0;
        this.k = new gq5(E0, this.b, this.c);
        this.a.b(of4Var, vaeVar);
    }

    public final void h(int r17, int r18, byte[] r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hq5.h(int, int, byte[]):void");
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        gq5 gq5Var = this.k;
        boolean z = this.n;
        gq5Var.i = i;
        gq5Var.l = j2;
        gq5Var.j = j;
        gq5Var.s = z;
        if (!gq5Var.b || i != 1) {
            if (gq5Var.c) {
                if (i != 5 && i != 1 && i != 2) {
                    return;
                }
            } else {
                return;
            }
        }
        fq5 fq5Var = gq5Var.m;
        gq5Var.m = gq5Var.n;
        gq5Var.n = fq5Var;
        fq5Var.b = false;
        fq5Var.a = false;
        gq5Var.h = 0;
        gq5Var.k = true;
    }

    @Override
    public final void d() {
    }
}
