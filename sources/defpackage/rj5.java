package defpackage;
public final class rj5 implements lx3 {
    public final f7a a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public dac j;
    public qj5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final lp7 d = new lp7(7);
    public final lp7 e = new lp7(8);
    public final lp7 f = new lp7(6);
    public long m = -9223372036854775807L;
    public final o58 o = new o58();

    public rj5(f7a f7aVar, boolean z, boolean z2) {
        this.a = f7aVar;
        this.b = z;
        this.c = z2;
    }

    public final void a(int r26, int r27, long r28, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rj5.a(int, int, long, long):void");
    }

    @Override
    public final void b(o58 o58Var) {
        int i;
        int i2;
        this.j.getClass();
        String str = nkc.a;
        int i3 = o58Var.b;
        int i4 = o58Var.c;
        byte[] bArr = o58Var.a;
        this.g += o58Var.a();
        this.j.e(o58Var.a(), o58Var);
        while (true) {
            int b = rod.b(bArr, i3, i4, this.h);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rj5.c(int, int, byte[]):void");
    }

    @Override
    public final void d() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        rod.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        qj5 qj5Var = this.k;
        if (qj5Var != null) {
            qj5Var.k = false;
            qj5Var.o = false;
            pj5 pj5Var = qj5Var.n;
            pj5Var.b = false;
            pj5Var.a = false;
        }
    }

    @Override
    public final void f() {
        this.j.getClass();
        String str = nkc.a;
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
    public final void h(na4 na4Var, tec tecVar) {
        tecVar.a();
        tecVar.b();
        this.i = tecVar.e;
        tecVar.b();
        dac o0 = na4Var.o0(tecVar.d, 2);
        this.j = o0;
        this.k = new qj5(o0, this.b, this.c);
        this.a.b(na4Var, tecVar);
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        qj5 qj5Var = this.k;
        boolean z = this.n;
        qj5Var.i = i;
        qj5Var.l = j2;
        qj5Var.j = j;
        qj5Var.s = z;
        if (!qj5Var.b || i != 1) {
            if (qj5Var.c) {
                if (i != 5 && i != 1 && i != 2) {
                    return;
                }
            } else {
                return;
            }
        }
        pj5 pj5Var = qj5Var.m;
        qj5Var.m = qj5Var.n;
        qj5Var.n = pj5Var;
        pj5Var.b = false;
        pj5Var.a = false;
        qj5Var.h = 0;
        qj5Var.k = true;
    }

    @Override
    public final void e() {
    }
}
