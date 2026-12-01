package defpackage;
public final class eh5 implements jw3 {
    public final f4a a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public x6c j;
    public dh5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final jn7 d = new jn7(7);
    public final jn7 e = new jn7(8);
    public final jn7 f = new jn7(6);
    public long m = -9223372036854775807L;
    public final j28 o = new j28();

    public eh5(f4a f4aVar, boolean z, boolean z2) {
        this.a = f4aVar;
        this.b = z;
        this.c = z2;
    }

    public final void a(int r26, int r27, long r28, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eh5.a(int, int, long, long):void");
    }

    @Override
    public final void b(j28 j28Var) {
        int i;
        int i2;
        this.j.getClass();
        String str = ghc.a;
        int i3 = j28Var.b;
        int i4 = j28Var.c;
        byte[] bArr = j28Var.a;
        this.g += j28Var.a();
        this.j.e(j28Var.a(), j28Var);
        while (true) {
            int b = hld.b(bArr, i3, i4, this.h);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eh5.c(int, int, byte[]):void");
    }

    @Override
    public final void d() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        hld.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        dh5 dh5Var = this.k;
        if (dh5Var != null) {
            dh5Var.k = false;
            dh5Var.o = false;
            ch5 ch5Var = dh5Var.n;
            ch5Var.b = false;
            ch5Var.a = false;
        }
    }

    @Override
    public final void f() {
        this.j.getClass();
        String str = ghc.a;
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
    public final void h(m94 m94Var, kbc kbcVar) {
        kbcVar.a();
        kbcVar.b();
        this.i = kbcVar.e;
        kbcVar.b();
        x6c c0 = m94Var.c0(kbcVar.d, 2);
        this.j = c0;
        this.k = new dh5(c0, this.b, this.c);
        this.a.b(m94Var, kbcVar);
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        dh5 dh5Var = this.k;
        boolean z = this.n;
        dh5Var.i = i;
        dh5Var.l = j2;
        dh5Var.j = j;
        dh5Var.s = z;
        if (!dh5Var.b || i != 1) {
            if (dh5Var.c) {
                if (i != 5 && i != 1 && i != 2) {
                    return;
                }
            } else {
                return;
            }
        }
        ch5 ch5Var = dh5Var.m;
        dh5Var.m = dh5Var.n;
        dh5Var.n = ch5Var;
        ch5Var.b = false;
        ch5Var.a = false;
        dh5Var.h = 0;
        dh5Var.k = true;
    }

    @Override
    public final void e() {
    }
}
