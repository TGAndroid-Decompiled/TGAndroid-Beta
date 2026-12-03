package defpackage;
public final class em7 implements ex3 {
    public final d38 a;
    public final fm7 b;
    public final String c;
    public final int d;
    public final String e;
    public v7c f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public em7(String str, int i, String str2) {
        d38 d38Var = new d38(4);
        this.a = d38Var;
        d38Var.a[0] = -1;
        this.b = new Object();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override
    public final void b(d38 d38Var) {
        boolean z;
        boolean z2;
        this.f.getClass();
        while (d38Var.a() > 0) {
            byte b = this.h;
            d38 d38Var2 = this.a;
            boolean z3 = true;
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        int min = Math.min(d38Var.a(), this.m - this.i);
                        this.f.e(min, d38Var);
                        int i = this.i + min;
                        this.i = i;
                        if (i >= this.m) {
                            if (this.n == -9223372036854775807L) {
                                z3 = false;
                            }
                            v2f.p(z3);
                            this.f.a(this.n, 1, this.m, 0, null);
                            this.n += this.l;
                            this.i = 0;
                            this.h = (byte) 0;
                        }
                    } else {
                        knb.c();
                        return;
                    }
                } else {
                    int min2 = Math.min(d38Var.a(), 4 - this.i);
                    d38Var.k(this.i, min2, d38Var2.a);
                    int i2 = this.i + min2;
                    this.i = i2;
                    if (i2 >= 4) {
                        d38Var2.N(0);
                        int m = d38Var2.m();
                        fm7 fm7Var = this.b;
                        if (!fm7Var.a(m)) {
                            this.i = 0;
                            this.h = (byte) 1;
                        } else {
                            this.m = fm7Var.c;
                            if (!this.j) {
                                this.l = (fm7Var.g * 1000000) / fm7Var.d;
                                dr4 dr4Var = new dr4();
                                dr4Var.a = this.g;
                                dr4Var.r = jk7.n(this.e);
                                dr4Var.s = jk7.n(fm7Var.b);
                                dr4Var.t = 4096;
                                dr4Var.M = fm7Var.e;
                                dr4Var.O = fm7Var.d;
                                dr4Var.d = this.c;
                                dr4Var.f = this.d;
                                this.f.g(new er4(dr4Var));
                                this.j = true;
                            }
                            d38Var2.N(0);
                            this.f.e(4, d38Var2);
                            this.h = (byte) 2;
                        }
                    }
                }
            } else {
                byte[] bArr = d38Var.a;
                int i3 = d38Var.b;
                int i4 = d38Var.c;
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
                            d38Var.N(i3 + 1);
                            this.k = false;
                            d38Var2.a[1] = bArr[i3];
                            this.i = 2;
                            this.h = (byte) 1;
                            break;
                        }
                        i3++;
                    } else {
                        d38Var.N(i4);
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
    public final void h(ha4 ha4Var, jcc jccVar) {
        jccVar.a();
        jccVar.b();
        this.g = jccVar.e;
        jccVar.b();
        this.f = ha4Var.e0(jccVar.d, 1);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void f() {
    }
}
