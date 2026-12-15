package defpackage;
public final class rk5 implements cy3 {
    public final p8a a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public hcc j;
    public qk5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final nq7 d = new nq7(7);
    public final nq7 e = new nq7(8);
    public final nq7 f = new nq7(6);
    public long m = -9223372036854775807L;
    public final v68 o = new v68();

    public rk5(p8a p8aVar, boolean z, boolean z2) {
        this.a = p8aVar;
        this.b = z;
        this.c = z2;
    }

    public final void a(int r26, int r27, long r28, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rk5.a(int, int, long, long):void");
    }

    @Override
    public final void b(v68 v68Var) {
        int i;
        int i2;
        this.j.getClass();
        String str = smc.a;
        int i3 = v68Var.b;
        int i4 = v68Var.c;
        byte[] bArr = v68Var.a;
        this.g += v68Var.a();
        this.j.e(v68Var.a(), v68Var);
        while (true) {
            int b = xqd.b(bArr, i3, i4, this.h);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rk5.c(int, int, byte[]):void");
    }

    @Override
    public final void d() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        xqd.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        qk5 qk5Var = this.k;
        if (qk5Var != null) {
            qk5Var.k = false;
            qk5Var.o = false;
            pk5 pk5Var = qk5Var.n;
            pk5Var.b = false;
            pk5Var.a = false;
        }
    }

    @Override
    public final void f() {
        this.j.getClass();
        String str = smc.a;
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
    public final void h(eb4 eb4Var, xgc xgcVar) {
        xgcVar.a();
        xgcVar.b();
        this.i = xgcVar.e;
        xgcVar.b();
        hcc m0 = eb4Var.m0(xgcVar.d, 2);
        this.j = m0;
        this.k = new qk5(m0, this.b, this.c);
        this.a.b(eb4Var, xgcVar);
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        qk5 qk5Var = this.k;
        boolean z = this.n;
        qk5Var.i = i;
        qk5Var.l = j2;
        qk5Var.j = j;
        qk5Var.s = z;
        if (!qk5Var.b || i != 1) {
            if (qk5Var.c) {
                if (i != 5 && i != 1 && i != 2) {
                    return;
                }
            } else {
                return;
            }
        }
        pk5 pk5Var = qk5Var.m;
        qk5Var.m = qk5Var.n;
        qk5Var.n = pk5Var;
        pk5Var.b = false;
        pk5Var.a = false;
        qk5Var.h = 0;
        qk5Var.k = true;
    }

    @Override
    public final void e() {
    }
}
