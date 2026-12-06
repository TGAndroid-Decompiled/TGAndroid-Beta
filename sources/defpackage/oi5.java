package defpackage;
public final class oi5 implements jx3 {
    public final r6a a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public p9c j;
    public ni5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final ro7 d = new ro7(7);
    public final ro7 e = new ro7(8);
    public final ro7 f = new ro7(6);
    public long m = -9223372036854775807L;
    public final r48 o = new r48();

    public oi5(r6a r6aVar, boolean z, boolean z2) {
        this.a = r6aVar;
        this.b = z;
        this.c = z2;
    }

    public final void a(int r26, int r27, long r28, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oi5.a(int, int, long, long):void");
    }

    @Override
    public final void b(r48 r48Var) {
        int i;
        int i2;
        this.j.getClass();
        String str = dkc.a;
        int i3 = r48Var.b;
        int i4 = r48Var.c;
        byte[] bArr = r48Var.a;
        this.g += r48Var.a();
        this.j.e(r48Var.a(), r48Var);
        while (true) {
            int b = fod.b(bArr, i3, i4, this.h);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oi5.c(int, int, byte[]):void");
    }

    @Override
    public final void d() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        fod.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        ni5 ni5Var = this.k;
        if (ni5Var != null) {
            ni5Var.k = false;
            ni5Var.o = false;
            mi5 mi5Var = ni5Var.n;
            mi5Var.b = false;
            mi5Var.a = false;
        }
    }

    @Override
    public final void f() {
        this.j.getClass();
        String str = dkc.a;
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
    public final void h(ka4 ka4Var, eec eecVar) {
        eecVar.a();
        eecVar.b();
        this.i = eecVar.e;
        eecVar.b();
        p9c a0 = ka4Var.a0(eecVar.d, 2);
        this.j = a0;
        this.k = new ni5(a0, this.b, this.c);
        this.a.b(ka4Var, eecVar);
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        ni5 ni5Var = this.k;
        boolean z = this.n;
        ni5Var.i = i;
        ni5Var.l = j2;
        ni5Var.j = j;
        ni5Var.s = z;
        if (!ni5Var.b || i != 1) {
            if (ni5Var.c) {
                if (i != 5 && i != 1 && i != 2) {
                    return;
                }
            } else {
                return;
            }
        }
        mi5 mi5Var = ni5Var.m;
        ni5Var.m = ni5Var.n;
        ni5Var.n = mi5Var;
        mi5Var.b = false;
        mi5Var.a = false;
        ni5Var.h = 0;
        ni5Var.k = true;
    }

    @Override
    public final void e() {
    }
}
