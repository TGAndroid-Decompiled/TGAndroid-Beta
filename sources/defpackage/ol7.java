package defpackage;
public final class ol7 implements jw3 {
    public final n28 a;
    public final pl7 b;
    public final String c;
    public final int d;
    public final String e;
    public c7c f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public ol7(String str, int i, String str2) {
        n28 n28Var = new n28(4);
        this.a = n28Var;
        n28Var.a[0] = -1;
        this.b = new Object();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override
    public final void b(n28 n28Var) {
        boolean z;
        boolean z2;
        this.f.getClass();
        while (n28Var.a() > 0) {
            byte b = this.h;
            n28 n28Var2 = this.a;
            boolean z3 = true;
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        int min = Math.min(n28Var.a(), this.m - this.i);
                        this.f.e(min, n28Var);
                        int i = this.i + min;
                        this.i = i;
                        if (i >= this.m) {
                            if (this.n == -9223372036854775807L) {
                                z3 = false;
                            }
                            y1f.p(z3);
                            this.f.a(this.n, 1, this.m, 0, null);
                            this.n += this.l;
                            this.i = 0;
                            this.h = (byte) 0;
                        }
                    } else {
                        rmb.c();
                        return;
                    }
                } else {
                    int min2 = Math.min(n28Var.a(), 4 - this.i);
                    n28Var.k(this.i, min2, n28Var2.a);
                    int i2 = this.i + min2;
                    this.i = i2;
                    if (i2 >= 4) {
                        n28Var2.N(0);
                        int m = n28Var2.m();
                        pl7 pl7Var = this.b;
                        if (!pl7Var.a(m)) {
                            this.i = 0;
                            this.h = (byte) 1;
                        } else {
                            this.m = pl7Var.c;
                            if (!this.j) {
                                this.l = (pl7Var.g * 1000000) / pl7Var.d;
                                iq4 iq4Var = new iq4();
                                iq4Var.a = this.g;
                                iq4Var.r = pj7.n(this.e);
                                iq4Var.s = pj7.n(pl7Var.b);
                                iq4Var.t = 4096;
                                iq4Var.M = pl7Var.e;
                                iq4Var.O = pl7Var.d;
                                iq4Var.d = this.c;
                                iq4Var.f = this.d;
                                this.f.g(new jq4(iq4Var));
                                this.j = true;
                            }
                            n28Var2.N(0);
                            this.f.e(4, n28Var2);
                            this.h = (byte) 2;
                        }
                    }
                }
            } else {
                byte[] bArr = n28Var.a;
                int i3 = n28Var.b;
                int i4 = n28Var.c;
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
                            n28Var.N(i3 + 1);
                            this.k = false;
                            n28Var2.a[1] = bArr[i3];
                            this.i = 2;
                            this.h = (byte) 1;
                            break;
                        }
                        i3++;
                    } else {
                        n28Var.N(i4);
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
    public final void h(m94 m94Var, qbc qbcVar) {
        qbcVar.a();
        qbcVar.b();
        this.g = qbcVar.e;
        qbcVar.b();
        this.f = m94Var.c0(qbcVar.d, 1);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void f() {
    }
}
