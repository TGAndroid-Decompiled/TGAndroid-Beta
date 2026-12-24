package defpackage;
public final class qq5 implements e24 {
    public final yha a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public vmc j;
    public pq5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final cy7 d = new cy7(7);
    public final cy7 e = new cy7(8);
    public final cy7 f = new cy7(6);
    public long m = -9223372036854775807L;
    public final ye8 o = new ye8();

    public qq5(yha yhaVar, boolean z, boolean z2) {
        this.a = yhaVar;
        this.b = z;
        this.c = z2;
    }

    @Override
    public final void a(ye8 ye8Var) {
        int i;
        int i2;
        this.j.getClass();
        String str = ayc.a;
        int i3 = ye8Var.b;
        int i4 = ye8Var.c;
        byte[] bArr = ye8Var.a;
        this.g += ye8Var.a();
        this.j.e(ye8Var.a(), ye8Var);
        while (true) {
            int b = v3e.b(bArr, i3, i4, this.h);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qq5.b(int, int, long, long):void");
    }

    @Override
    public final void c() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        v3e.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        pq5 pq5Var = this.k;
        if (pq5Var != null) {
            pq5Var.k = false;
            pq5Var.o = false;
            oq5 oq5Var = pq5Var.n;
            oq5Var.b = false;
            oq5Var.a = false;
        }
    }

    @Override
    public final void e() {
        this.j.getClass();
        String str = ayc.a;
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
    public final void g(vf4 vf4Var, rrc rrcVar) {
        rrcVar.a();
        rrcVar.b();
        this.i = rrcVar.e;
        rrcVar.b();
        vmc n1 = vf4Var.n1(rrcVar.d, 2);
        this.j = n1;
        this.k = new pq5(n1, this.b, this.c);
        this.a.b(vf4Var, rrcVar);
    }

    public final void h(int r17, int r18, byte[] r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qq5.h(int, int, byte[]):void");
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        pq5 pq5Var = this.k;
        boolean z = this.n;
        pq5Var.i = i;
        pq5Var.l = j2;
        pq5Var.j = j;
        pq5Var.s = z;
        if (!pq5Var.b || i != 1) {
            if (pq5Var.c) {
                if (i != 5 && i != 1 && i != 2) {
                    return;
                }
            } else {
                return;
            }
        }
        oq5 oq5Var = pq5Var.m;
        pq5Var.m = pq5Var.n;
        pq5Var.n = oq5Var;
        oq5Var.b = false;
        oq5Var.a = false;
        pq5Var.h = 0;
        pq5Var.k = true;
    }

    @Override
    public final void d() {
    }
}
