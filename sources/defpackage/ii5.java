package defpackage;
public final class ii5 implements fx3 {
    public final h6a a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public j9c j;
    public hi5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final lo7 d = new lo7(7);
    public final lo7 e = new lo7(8);
    public final lo7 f = new lo7(6);
    public long m = -9223372036854775807L;
    public final l48 o = new l48();

    public ii5(h6a h6aVar, boolean z, boolean z2) {
        this.a = h6aVar;
        this.b = z;
        this.c = z2;
    }

    public final void a(int r26, int r27, long r28, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ii5.a(int, int, long, long):void");
    }

    @Override
    public final void b(l48 l48Var) {
        int i;
        int i2;
        this.j.getClass();
        String str = wjc.a;
        int i3 = l48Var.b;
        int i4 = l48Var.c;
        byte[] bArr = l48Var.a;
        this.g += l48Var.a();
        this.j.e(l48Var.a(), l48Var);
        while (true) {
            int b = aod.b(bArr, i3, i4, this.h);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ii5.c(int, int, byte[]):void");
    }

    @Override
    public final void d() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        aod.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        hi5 hi5Var = this.k;
        if (hi5Var != null) {
            hi5Var.k = false;
            hi5Var.o = false;
            gi5 gi5Var = hi5Var.n;
            gi5Var.b = false;
            gi5Var.a = false;
        }
    }

    @Override
    public final void f() {
        this.j.getClass();
        String str = wjc.a;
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
    public final void h(ga4 ga4Var, ydc ydcVar) {
        ydcVar.a();
        ydcVar.b();
        this.i = ydcVar.e;
        ydcVar.b();
        j9c e0 = ga4Var.e0(ydcVar.d, 2);
        this.j = e0;
        this.k = new hi5(e0, this.b, this.c);
        this.a.b(ga4Var, ydcVar);
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        hi5 hi5Var = this.k;
        boolean z = this.n;
        hi5Var.i = i;
        hi5Var.l = j2;
        hi5Var.j = j;
        hi5Var.s = z;
        if (!hi5Var.b || i != 1) {
            if (hi5Var.c) {
                if (i != 5 && i != 1 && i != 2) {
                    return;
                }
            } else {
                return;
            }
        }
        gi5 gi5Var = hi5Var.m;
        hi5Var.m = hi5Var.n;
        hi5Var.n = gi5Var;
        gi5Var.b = false;
        gi5Var.a = false;
        hi5Var.h = 0;
        hi5Var.k = true;
    }

    @Override
    public final void e() {
    }
}
