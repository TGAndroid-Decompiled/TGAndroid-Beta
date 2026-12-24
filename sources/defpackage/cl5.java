package defpackage;
public final class cl5 implements dy3 {
    public final kaa a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public wec j;
    public bl5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final pr7 d = new pr7(7);
    public final pr7 e = new pr7(8);
    public final pr7 f = new pr7(6);
    public long m = -9223372036854775807L;
    public final m88 o = new m88();

    public cl5(kaa kaaVar, boolean z, boolean z2) {
        this.a = kaaVar;
        this.b = z;
        this.c = z2;
    }

    public final void a(int r26, int r27, long r28, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cl5.a(int, int, long, long):void");
    }

    @Override
    public final void b(m88 m88Var) {
        int i;
        int i2;
        this.j.getClass();
        String str = spc.a;
        int i3 = m88Var.b;
        int i4 = m88Var.c;
        byte[] bArr = m88Var.a;
        this.g += m88Var.a();
        this.j.e(m88Var.a(), m88Var);
        while (true) {
            int b = eud.b(bArr, i3, i4, this.h);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cl5.c(int, int, byte[]):void");
    }

    @Override
    public final void d() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        eud.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        bl5 bl5Var = this.k;
        if (bl5Var != null) {
            bl5Var.k = false;
            bl5Var.o = false;
            al5 al5Var = bl5Var.n;
            al5Var.b = false;
            al5Var.a = false;
        }
    }

    @Override
    public final void f() {
        this.j.getClass();
        String str = spc.a;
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
    public final void h(bb4 bb4Var, ljc ljcVar) {
        ljcVar.a();
        ljcVar.b();
        this.i = ljcVar.e;
        ljcVar.b();
        wec r0 = bb4Var.r0(ljcVar.d, 2);
        this.j = r0;
        this.k = new bl5(r0, this.b, this.c);
        this.a.b(bb4Var, ljcVar);
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        bl5 bl5Var = this.k;
        boolean z = this.n;
        bl5Var.i = i;
        bl5Var.l = j2;
        bl5Var.j = j;
        bl5Var.s = z;
        if (!bl5Var.b || i != 1) {
            if (bl5Var.c) {
                if (i != 5 && i != 1 && i != 2) {
                    return;
                }
            } else {
                return;
            }
        }
        al5 al5Var = bl5Var.m;
        bl5Var.m = bl5Var.n;
        bl5Var.n = al5Var;
        al5Var.b = false;
        al5Var.a = false;
        bl5Var.h = 0;
        bl5Var.k = true;
    }

    @Override
    public final void e() {
    }
}
