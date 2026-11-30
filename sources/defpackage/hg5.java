package defpackage;
public final class hg5 implements mv3 {
    public final g3a a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public v5c j;
    public gg5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final km7 d = new km7(7);
    public final km7 e = new km7(8);
    public final km7 f = new km7(6);
    public long m = -9223372036854775807L;
    public final i18 o = new i18();

    public hg5(g3a g3aVar, boolean z, boolean z2) {
        this.a = g3aVar;
        this.b = z;
        this.c = z2;
    }

    public final void a(int r26, int r27, long r28, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hg5.a(int, int, long, long):void");
    }

    @Override
    public final void b(i18 i18Var) {
        int i;
        int i2;
        this.j.getClass();
        String str = egc.a;
        int i3 = i18Var.b;
        int i4 = i18Var.c;
        byte[] bArr = i18Var.a;
        this.g += i18Var.a();
        this.j.e(i18Var.a(), i18Var);
        while (true) {
            int b = hkd.b(bArr, i3, i4, this.h);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hg5.c(int, int, byte[]):void");
    }

    @Override
    public final void d() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        hkd.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        gg5 gg5Var = this.k;
        if (gg5Var != null) {
            gg5Var.k = false;
            gg5Var.o = false;
            fg5 fg5Var = gg5Var.n;
            fg5Var.b = false;
            fg5Var.a = false;
        }
    }

    @Override
    public final void f() {
        this.j.getClass();
        String str = egc.a;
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
    public final void h(r84 r84Var, iac iacVar) {
        iacVar.a();
        iacVar.b();
        this.i = iacVar.e;
        iacVar.b();
        v5c e0 = r84Var.e0(iacVar.d, 2);
        this.j = e0;
        this.k = new gg5(e0, this.b, this.c);
        this.a.b(r84Var, iacVar);
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        gg5 gg5Var = this.k;
        boolean z = this.n;
        gg5Var.i = i;
        gg5Var.l = j2;
        gg5Var.j = j;
        gg5Var.s = z;
        if (!gg5Var.b || i != 1) {
            if (gg5Var.c) {
                if (i != 5 && i != 1 && i != 2) {
                    return;
                }
            } else {
                return;
            }
        }
        fg5 fg5Var = gg5Var.m;
        gg5Var.m = gg5Var.n;
        gg5Var.n = fg5Var;
        fg5Var.b = false;
        fg5Var.a = false;
        gg5Var.h = 0;
        gg5Var.k = true;
    }

    @Override
    public final void e() {
    }
}
