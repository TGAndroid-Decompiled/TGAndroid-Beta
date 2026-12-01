package defpackage;
public final class fh5 implements kw3 {
    public final i4a a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public a7c j;
    public eh5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final kn7 d = new kn7(7);
    public final kn7 e = new kn7(8);
    public final kn7 f = new kn7(6);
    public long m = -9223372036854775807L;
    public final m28 o = new m28();

    public fh5(i4a i4aVar, boolean z, boolean z2) {
        this.a = i4aVar;
        this.b = z;
        this.c = z2;
    }

    public final void a(int r26, int r27, long r28, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fh5.a(int, int, long, long):void");
    }

    @Override
    public final void b(m28 m28Var) {
        int i;
        int i2;
        this.j.getClass();
        String str = jhc.a;
        int i3 = m28Var.b;
        int i4 = m28Var.c;
        byte[] bArr = m28Var.a;
        this.g += m28Var.a();
        this.j.e(m28Var.a(), m28Var);
        while (true) {
            int b = kld.b(bArr, i3, i4, this.h);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fh5.c(int, int, byte[]):void");
    }

    @Override
    public final void d() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        kld.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        eh5 eh5Var = this.k;
        if (eh5Var != null) {
            eh5Var.k = false;
            eh5Var.o = false;
            dh5 dh5Var = eh5Var.n;
            dh5Var.b = false;
            dh5Var.a = false;
        }
    }

    @Override
    public final void f() {
        this.j.getClass();
        String str = jhc.a;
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
    public final void h(n94 n94Var, nbc nbcVar) {
        nbcVar.a();
        nbcVar.b();
        this.i = nbcVar.e;
        nbcVar.b();
        a7c c0 = n94Var.c0(nbcVar.d, 2);
        this.j = c0;
        this.k = new eh5(c0, this.b, this.c);
        this.a.b(n94Var, nbcVar);
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        eh5 eh5Var = this.k;
        boolean z = this.n;
        eh5Var.i = i;
        eh5Var.l = j2;
        eh5Var.j = j;
        eh5Var.s = z;
        if (!eh5Var.b || i != 1) {
            if (eh5Var.c) {
                if (i != 5 && i != 1 && i != 2) {
                    return;
                }
            } else {
                return;
            }
        }
        dh5 dh5Var = eh5Var.m;
        eh5Var.m = eh5Var.n;
        eh5Var.n = dh5Var;
        dh5Var.b = false;
        dh5Var.a = false;
        eh5Var.h = 0;
        eh5Var.k = true;
    }

    @Override
    public final void e() {
    }
}
