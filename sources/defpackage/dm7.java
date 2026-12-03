package defpackage;
public final class dm7 implements dx3 {
    public final c38 a;
    public final em7 b;
    public final String c;
    public final int d;
    public final String e;
    public u7c f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public dm7(String str, int i, String str2) {
        c38 c38Var = new c38(4);
        this.a = c38Var;
        c38Var.a[0] = -1;
        this.b = new Object();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override
    public final void b(c38 c38Var) {
        boolean z;
        boolean z2;
        this.f.getClass();
        while (c38Var.a() > 0) {
            byte b = this.h;
            c38 c38Var2 = this.a;
            boolean z3 = true;
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        int min = Math.min(c38Var.a(), this.m - this.i);
                        this.f.e(min, c38Var);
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
                        jnb.c();
                        return;
                    }
                } else {
                    int min2 = Math.min(c38Var.a(), 4 - this.i);
                    c38Var.k(this.i, min2, c38Var2.a);
                    int i2 = this.i + min2;
                    this.i = i2;
                    if (i2 >= 4) {
                        c38Var2.N(0);
                        int m = c38Var2.m();
                        em7 em7Var = this.b;
                        if (!em7Var.a(m)) {
                            this.i = 0;
                            this.h = (byte) 1;
                        } else {
                            this.m = em7Var.c;
                            if (!this.j) {
                                this.l = (em7Var.g * 1000000) / em7Var.d;
                                br4 br4Var = new br4();
                                br4Var.a = this.g;
                                br4Var.r = ik7.n(this.e);
                                br4Var.s = ik7.n(em7Var.b);
                                br4Var.t = 4096;
                                br4Var.M = em7Var.e;
                                br4Var.O = em7Var.d;
                                br4Var.d = this.c;
                                br4Var.f = this.d;
                                this.f.g(new cr4(br4Var));
                                this.j = true;
                            }
                            c38Var2.N(0);
                            this.f.e(4, c38Var2);
                            this.h = (byte) 2;
                        }
                    }
                }
            } else {
                byte[] bArr = c38Var.a;
                int i3 = c38Var.b;
                int i4 = c38Var.c;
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
                            c38Var.N(i3 + 1);
                            this.k = false;
                            c38Var2.a[1] = bArr[i3];
                            this.i = 2;
                            this.h = (byte) 1;
                            break;
                        }
                        i3++;
                    } else {
                        c38Var.N(i4);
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
    public final void h(ga4 ga4Var, icc iccVar) {
        iccVar.a();
        iccVar.b();
        this.g = iccVar.e;
        iccVar.b();
        this.f = ga4Var.e0(iccVar.d, 1);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void f() {
    }
}
