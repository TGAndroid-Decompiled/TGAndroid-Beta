package defpackage;
public final class vk5 implements zy3 {
    public final r9a a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public e0f j;
    public uk5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final zr7 d = new zr7(7);
    public final zr7 e = new zr7(8);
    public final zr7 f = new zr7(6);
    public long m = -9223372036854775807L;
    public final r88 o = new r88();

    public vk5(r9a r9aVar, boolean z, boolean z2) {
        this.a = r9aVar;
        this.b = z;
        this.c = z2;
    }

    public final void a(int r26, int r27, long r28, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vk5.a(int, int, long, long):void");
    }

    public final void b(int r17, int r18, byte[] r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vk5.b(int, int, byte[]):void");
    }

    public final void c(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        uk5 uk5Var = this.k;
        boolean z = this.n;
        uk5Var.i = i;
        uk5Var.l = j2;
        uk5Var.j = j;
        uk5Var.s = z;
        if (!uk5Var.b || i != 1) {
            if (uk5Var.c) {
                if (i != 5 && i != 1 && i != 2) {
                    return;
                }
            } else {
                return;
            }
        }
        tk5 tk5Var = uk5Var.m;
        uk5Var.m = uk5Var.n;
        uk5Var.n = tk5Var;
        tk5Var.b = false;
        tk5Var.a = false;
        uk5Var.h = 0;
        uk5Var.k = true;
    }

    @Override
    public final void e(r88 r88Var) {
        int i;
        int i2;
        this.j.getClass();
        String str = lbf.a;
        int i3 = r88Var.b;
        int i4 = r88Var.c;
        byte[] bArr = r88Var.a;
        this.g += r88Var.a();
        this.j.e(r88Var.a(), r88Var);
        while (true) {
            int b = thg.b(bArr, i3, i4, this.h);
            if (b == i4) {
                b(i3, i4, bArr);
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
                b(i3, i6, bArr);
            }
            int i9 = i4 - i6;
            long j = this.g - i9;
            if (i8 < 0) {
                i2 = -i8;
            } else {
                i2 = 0;
            }
            a(i9, i2, j, this.m);
            c(j, i5, this.m);
            i3 = i6 + i7;
        }
    }

    @Override
    public final void g() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        thg.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        uk5 uk5Var = this.k;
        if (uk5Var != null) {
            uk5Var.k = false;
            uk5Var.o = false;
            tk5 tk5Var = uk5Var.n;
            tk5Var.b = false;
            tk5Var.a = false;
        }
    }

    @Override
    public final void i() {
        this.j.getClass();
        String str = lbf.a;
        this.a.d.d(0);
        a(0, 0, this.g, this.m);
        c(this.g, 9, this.m);
        a(0, 0, this.g, this.m);
    }

    @Override
    public final void j(int i, long j) {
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
    public final void k(zb4 zb4Var, g5f g5fVar) {
        g5fVar.a();
        g5fVar.b();
        this.i = g5fVar.e;
        g5fVar.b();
        e0f Z0 = zb4Var.Z0(g5fVar.d, 2);
        this.j = Z0;
        this.k = new uk5(Z0, this.b, this.c);
        this.a.b(zb4Var, g5fVar);
    }

    @Override
    public final void h() {
    }
}
