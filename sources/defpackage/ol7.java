package defpackage;
public final class ol7 implements kw3 {
    public final m28 a;
    public final pl7 b;
    public final String c;
    public final int d;
    public final String e;
    public a7c f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public ol7(String str, int i, String str2) {
        m28 m28Var = new m28(4);
        this.a = m28Var;
        m28Var.a[0] = -1;
        this.b = new Object();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override
    public final void b(m28 m28Var) {
        boolean z;
        boolean z2;
        this.f.getClass();
        while (m28Var.a() > 0) {
            byte b = this.h;
            m28 m28Var2 = this.a;
            boolean z3 = true;
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        int min = Math.min(m28Var.a(), this.m - this.i);
                        this.f.e(min, m28Var);
                        int i = this.i + min;
                        this.i = i;
                        if (i >= this.m) {
                            if (this.n == -9223372036854775807L) {
                                z3 = false;
                            }
                            x1f.p(z3);
                            this.f.a(this.n, 1, this.m, 0, null);
                            this.n += this.l;
                            this.i = 0;
                            this.h = (byte) 0;
                        }
                    } else {
                        qmb.c();
                        return;
                    }
                } else {
                    int min2 = Math.min(m28Var.a(), 4 - this.i);
                    m28Var.k(this.i, min2, m28Var2.a);
                    int i2 = this.i + min2;
                    this.i = i2;
                    if (i2 >= 4) {
                        m28Var2.N(0);
                        int m = m28Var2.m();
                        pl7 pl7Var = this.b;
                        if (!pl7Var.a(m)) {
                            this.i = 0;
                            this.h = (byte) 1;
                        } else {
                            this.m = pl7Var.c;
                            if (!this.j) {
                                this.l = (pl7Var.g * 1000000) / pl7Var.d;
                                jq4 jq4Var = new jq4();
                                jq4Var.a = this.g;
                                jq4Var.r = pj7.n(this.e);
                                jq4Var.s = pj7.n(pl7Var.b);
                                jq4Var.t = 4096;
                                jq4Var.M = pl7Var.e;
                                jq4Var.O = pl7Var.d;
                                jq4Var.d = this.c;
                                jq4Var.f = this.d;
                                this.f.g(new kq4(jq4Var));
                                this.j = true;
                            }
                            m28Var2.N(0);
                            this.f.e(4, m28Var2);
                            this.h = (byte) 2;
                        }
                    }
                }
            } else {
                byte[] bArr = m28Var.a;
                int i3 = m28Var.b;
                int i4 = m28Var.c;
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
                            m28Var.N(i3 + 1);
                            this.k = false;
                            m28Var2.a[1] = bArr[i3];
                            this.i = 2;
                            this.h = (byte) 1;
                            break;
                        }
                        i3++;
                    } else {
                        m28Var.N(i4);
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
    public final void h(n94 n94Var, nbc nbcVar) {
        nbcVar.a();
        nbcVar.b();
        this.g = nbcVar.e;
        nbcVar.b();
        this.f = n94Var.c0(nbcVar.d, 1);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void f() {
    }
}
