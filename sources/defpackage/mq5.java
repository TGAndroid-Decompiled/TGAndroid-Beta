package defpackage;
public final class mq5 implements d24 {
    public final yga a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public llc j;
    public lq5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final ox7 d = new ox7(7);
    public final ox7 e = new ox7(8);
    public final ox7 f = new ox7(6);
    public long m = -9223372036854775807L;
    public final yd8 o = new yd8();

    public mq5(yga ygaVar, boolean z, boolean z2) {
        this.a = ygaVar;
        this.b = z;
        this.c = z2;
    }

    @Override
    public final void a(yd8 yd8Var) {
        int i;
        int i2;
        this.j.getClass();
        String str = swc.a;
        int i3 = yd8Var.b;
        int i4 = yd8Var.c;
        byte[] bArr = yd8Var.a;
        this.g += yd8Var.a();
        this.j.e(yd8Var.a(), yd8Var);
        while (true) {
            int b = b3e.b(bArr, i3, i4, this.h);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq5.b(int, int, long, long):void");
    }

    @Override
    public final void c() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        b3e.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        lq5 lq5Var = this.k;
        if (lq5Var != null) {
            lq5Var.k = false;
            lq5Var.o = false;
            kq5 kq5Var = lq5Var.n;
            kq5Var.b = false;
            kq5Var.a = false;
        }
    }

    @Override
    public final void e() {
        this.j.getClass();
        String str = swc.a;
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
    public final void g(tf4 tf4Var, iqc iqcVar) {
        iqcVar.a();
        iqcVar.b();
        this.i = iqcVar.e;
        iqcVar.b();
        llc m1 = tf4Var.m1(iqcVar.d, 2);
        this.j = m1;
        this.k = new lq5(m1, this.b, this.c);
        this.a.b(tf4Var, iqcVar);
    }

    public final void h(int r17, int r18, byte[] r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq5.h(int, int, byte[]):void");
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        lq5 lq5Var = this.k;
        boolean z = this.n;
        lq5Var.i = i;
        lq5Var.l = j2;
        lq5Var.j = j;
        lq5Var.s = z;
        if (!lq5Var.b || i != 1) {
            if (lq5Var.c) {
                if (i != 5 && i != 1 && i != 2) {
                    return;
                }
            } else {
                return;
            }
        }
        kq5 kq5Var = lq5Var.m;
        lq5Var.m = lq5Var.n;
        lq5Var.n = kq5Var;
        kq5Var.b = false;
        kq5Var.a = false;
        lq5Var.h = 0;
        lq5Var.k = true;
    }

    @Override
    public final void d() {
    }
}
