package defpackage;
public final class mu7 implements x04 {
    public final jd8 a;
    public final nu7 b;
    public final String c;
    public final int d;
    public final String e;
    public rkc f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public mu7(String str, int i, String str2) {
        jd8 jd8Var = new jd8(4);
        this.a = jd8Var;
        jd8Var.a[0] = -1;
        this.b = new Object();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override
    public final void b(jd8 jd8Var) {
        boolean z;
        boolean z2;
        this.f.getClass();
        while (jd8Var.a() > 0) {
            byte b = this.h;
            jd8 jd8Var2 = this.a;
            boolean z3 = true;
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        int min = Math.min(jd8Var.a(), this.m - this.i);
                        this.f.e(min, jd8Var);
                        int i = this.i + min;
                        this.i = i;
                        if (i >= this.m) {
                            if (this.n == -9223372036854775807L) {
                                z3 = false;
                            }
                            nif.q(z3);
                            this.f.a(this.n, 1, this.m, 0, null);
                            this.n += this.l;
                            this.i = 0;
                            this.h = (byte) 0;
                        }
                    } else {
                        wzb.a();
                        return;
                    }
                } else {
                    int min2 = Math.min(jd8Var.a(), 4 - this.i);
                    jd8Var.k(this.i, min2, jd8Var2.a);
                    int i2 = this.i + min2;
                    this.i = i2;
                    if (i2 >= 4) {
                        jd8Var2.N(0);
                        int m = jd8Var2.m();
                        nu7 nu7Var = this.b;
                        if (!nu7Var.a(m)) {
                            this.i = 0;
                            this.h = (byte) 1;
                        } else {
                            this.m = nu7Var.c;
                            if (!this.j) {
                                this.l = (nu7Var.g * 1000000) / nu7Var.d;
                                dw4 dw4Var = new dw4();
                                dw4Var.a = this.g;
                                dw4Var.r = ns7.n(this.e);
                                dw4Var.s = ns7.n(nu7Var.b);
                                dw4Var.t = 4096;
                                dw4Var.M = nu7Var.e;
                                dw4Var.O = nu7Var.d;
                                dw4Var.d = this.c;
                                dw4Var.f = this.d;
                                this.f.g(new ew4(dw4Var));
                                this.j = true;
                            }
                            jd8Var2.N(0);
                            this.f.e(4, jd8Var2);
                            this.h = (byte) 2;
                        }
                    }
                }
            } else {
                byte[] bArr = jd8Var.a;
                int i3 = jd8Var.b;
                int i4 = jd8Var.c;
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
                            jd8Var.N(i3 + 1);
                            this.k = false;
                            jd8Var2.a[1] = bArr[i3];
                            this.i = 2;
                            this.h = (byte) 1;
                            break;
                        }
                        i3++;
                    } else {
                        jd8Var.N(i4);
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
    public final void h(re4 re4Var, mpc mpcVar) {
        mpcVar.a();
        mpcVar.b();
        this.g = mpcVar.e;
        mpcVar.b();
        this.f = re4Var.I1(mpcVar.d, 1);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void f() {
    }
}
