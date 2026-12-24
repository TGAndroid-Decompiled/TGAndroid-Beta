package defpackage;
public final class tp7 implements dy3 {
    public final m88 a;
    public final up7 b;
    public final String c;
    public final int d;
    public final String e;
    public wec f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public tp7(String str, int i, String str2) {
        m88 m88Var = new m88(4);
        this.a = m88Var;
        m88Var.a[0] = -1;
        this.b = new Object();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override
    public final void b(m88 m88Var) {
        boolean z;
        boolean z2;
        this.f.getClass();
        while (m88Var.a() > 0) {
            byte b = this.h;
            m88 m88Var2 = this.a;
            boolean z3 = true;
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        int min = Math.min(m88Var.a(), this.m - this.i);
                        this.f.e(min, m88Var);
                        int i = this.i + min;
                        this.i = i;
                        if (i >= this.m) {
                            if (this.n == -9223372036854775807L) {
                                z3 = false;
                            }
                            vaf.p(z3);
                            this.f.a(this.n, 1, this.m, 0, null);
                            this.n += this.l;
                            this.i = 0;
                            this.h = (byte) 0;
                        }
                    } else {
                        cub.a();
                        return;
                    }
                } else {
                    int min2 = Math.min(m88Var.a(), 4 - this.i);
                    m88Var.k(this.i, min2, m88Var2.a);
                    int i2 = this.i + min2;
                    this.i = i2;
                    if (i2 >= 4) {
                        m88Var2.N(0);
                        int m = m88Var2.m();
                        up7 up7Var = this.b;
                        if (!up7Var.a(m)) {
                            this.i = 0;
                            this.h = (byte) 1;
                        } else {
                            this.m = up7Var.c;
                            if (!this.j) {
                                this.l = (up7Var.g * 1000000) / up7Var.d;
                                hs4 hs4Var = new hs4();
                                hs4Var.a = this.g;
                                hs4Var.r = yn7.n(this.e);
                                hs4Var.s = yn7.n(up7Var.b);
                                hs4Var.t = 4096;
                                hs4Var.M = up7Var.e;
                                hs4Var.O = up7Var.d;
                                hs4Var.d = this.c;
                                hs4Var.f = this.d;
                                this.f.g(new is4(hs4Var));
                                this.j = true;
                            }
                            m88Var2.N(0);
                            this.f.e(4, m88Var2);
                            this.h = (byte) 2;
                        }
                    }
                }
            } else {
                byte[] bArr = m88Var.a;
                int i3 = m88Var.b;
                int i4 = m88Var.c;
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
                            m88Var.N(i3 + 1);
                            this.k = false;
                            m88Var2.a[1] = bArr[i3];
                            this.i = 2;
                            this.h = (byte) 1;
                            break;
                        }
                        i3++;
                    } else {
                        m88Var.N(i4);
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
    public final void h(bb4 bb4Var, ljc ljcVar) {
        ljcVar.a();
        ljcVar.b();
        this.g = ljcVar.e;
        ljcVar.b();
        this.f = bb4Var.r0(ljcVar.d, 1);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void f() {
    }
}
