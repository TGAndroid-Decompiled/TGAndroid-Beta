package defpackage;
public final class pl7 implements hx3 {
    public final h48 a;
    public final ql7 b;
    public final String c;
    public final int d;
    public final String e;
    public m8f f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public pl7(String str, int i, String str2) {
        h48 h48Var = new h48(4);
        this.a = h48Var;
        h48Var.a[0] = -1;
        this.b = new Object();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override
    public final void c(h48 h48Var) {
        boolean z;
        boolean z2;
        this.f.getClass();
        while (h48Var.a() > 0) {
            byte b = this.h;
            h48 h48Var2 = this.a;
            boolean z3 = true;
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        int min = Math.min(h48Var.a(), this.m - this.i);
                        this.f.e(min, h48Var);
                        int i = this.i + min;
                        this.i = i;
                        if (i >= this.m) {
                            if (this.n == -9223372036854775807L) {
                                z3 = false;
                            }
                            a7i.q(z3);
                            this.f.a(this.n, 1, this.m, 0, null);
                            this.n += this.l;
                            this.i = 0;
                            this.h = (byte) 0;
                        }
                    } else {
                        une.a();
                        return;
                    }
                } else {
                    int min2 = Math.min(h48Var.a(), 4 - this.i);
                    h48Var.k(this.i, min2, h48Var2.a);
                    int i2 = this.i + min2;
                    this.i = i2;
                    if (i2 >= 4) {
                        h48Var2.N(0);
                        int m = h48Var2.m();
                        ql7 ql7Var = this.b;
                        if (!ql7Var.a(m)) {
                            this.i = 0;
                            this.h = (byte) 1;
                        } else {
                            this.m = ql7Var.c;
                            if (!this.j) {
                                this.l = (ql7Var.g * 1000000) / ql7Var.d;
                                pq4 pq4Var = new pq4();
                                pq4Var.a = this.g;
                                pq4Var.r = rj7.n(this.e);
                                pq4Var.s = rj7.n(ql7Var.b);
                                pq4Var.t = 4096;
                                pq4Var.M = ql7Var.e;
                                pq4Var.O = ql7Var.d;
                                pq4Var.d = this.c;
                                pq4Var.f = this.d;
                                this.f.g(new qq4(pq4Var));
                                this.j = true;
                            }
                            h48Var2.N(0);
                            this.f.e(4, h48Var2);
                            this.h = (byte) 2;
                        }
                    }
                }
            } else {
                byte[] bArr = h48Var.a;
                int i3 = h48Var.b;
                int i4 = h48Var.c;
                while (true) {
                    if (i3 < i4) {
                        byte b2 = bArr[i3];
                        if ((b2 & 255) == 255) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (this.k && (b2 & 224) == 224) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        this.k = z;
                        if (z2) {
                            h48Var.N(i3 + 1);
                            this.k = false;
                            h48Var2.a[1] = bArr[i3];
                            this.i = 2;
                            this.h = (byte) 1;
                            break;
                        }
                        i3++;
                    } else {
                        h48Var.N(i4);
                        break;
                    }
                }
            }
        }
    }

    @Override
    public final void d() {
        this.h = (byte) 0;
        this.i = 0;
        this.k = false;
        this.n = -9223372036854775807L;
    }

    @Override
    public final void g(int i, long j) {
        this.n = j;
    }

    @Override
    public final void h(y94 y94Var, mdf mdfVar) {
        mdfVar.a();
        mdfVar.b();
        this.g = mdfVar.e;
        mdfVar.b();
        this.f = y94Var.D1(mdfVar.d, 1);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void f() {
    }
}
