package defpackage;
public final class pk5 implements cy3 {
    public final n8a a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public fcc j;
    public ok5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final lq7 d = new lq7(7);
    public final lq7 e = new lq7(8);
    public final lq7 f = new lq7(6);
    public long m = -9223372036854775807L;
    public final t68 o = new t68();

    public pk5(n8a n8aVar, boolean z, boolean z2) {
        this.a = n8aVar;
        this.b = z;
        this.c = z2;
    }

    public final void a(int r26, int r27, long r28, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk5.a(int, int, long, long):void");
    }

    @Override
    public final void b(t68 t68Var) {
        int i;
        int i2;
        this.j.getClass();
        String str = pmc.a;
        int i3 = t68Var.b;
        int i4 = t68Var.c;
        byte[] bArr = t68Var.a;
        this.g += t68Var.a();
        this.j.e(t68Var.a(), t68Var);
        while (true) {
            int b = vqd.b(bArr, i3, i4, this.h);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk5.c(int, int, byte[]):void");
    }

    @Override
    public final void d() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        vqd.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        ok5 ok5Var = this.k;
        if (ok5Var != null) {
            ok5Var.k = false;
            ok5Var.o = false;
            nk5 nk5Var = ok5Var.n;
            nk5Var.b = false;
            nk5Var.a = false;
        }
    }

    @Override
    public final void f() {
        this.j.getClass();
        String str = pmc.a;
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
    public final void h(eb4 eb4Var, vgc vgcVar) {
        vgcVar.a();
        vgcVar.b();
        this.i = vgcVar.e;
        vgcVar.b();
        fcc m0 = eb4Var.m0(vgcVar.d, 2);
        this.j = m0;
        this.k = new ok5(m0, this.b, this.c);
        this.a.b(eb4Var, vgcVar);
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        ok5 ok5Var = this.k;
        boolean z = this.n;
        ok5Var.i = i;
        ok5Var.l = j2;
        ok5Var.j = j;
        ok5Var.s = z;
        if (!ok5Var.b || i != 1) {
            if (ok5Var.c) {
                if (i != 5 && i != 1 && i != 2) {
                    return;
                }
            } else {
                return;
            }
        }
        nk5 nk5Var = ok5Var.m;
        ok5Var.m = ok5Var.n;
        ok5Var.n = nk5Var;
        nk5Var.b = false;
        nk5Var.a = false;
        ok5Var.h = 0;
        ok5Var.k = true;
    }

    @Override
    public final void e() {
    }
}
