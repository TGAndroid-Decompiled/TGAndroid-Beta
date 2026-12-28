package defpackage;
public final class qo7 implements yy3 {
    public final z68 a;
    public final ro7 b;
    public final String c;
    public final int d;
    public final String e;
    public axe f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public qo7(String str, int i, String str2) {
        z68 z68Var = new z68(4);
        this.a = z68Var;
        z68Var.a[0] = -1;
        this.b = new Object();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override
    public final void e(z68 z68Var) {
        boolean z;
        boolean z2;
        this.f.getClass();
        while (z68Var.a() > 0) {
            byte b = this.h;
            z68 z68Var2 = this.a;
            boolean z3 = true;
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        int min = Math.min(z68Var.a(), this.m - this.i);
                        this.f.e(min, z68Var);
                        int i = this.i + min;
                        this.i = i;
                        if (i >= this.m) {
                            if (this.n == -9223372036854775807L) {
                                z3 = false;
                            }
                            evh.q(z3);
                            this.f.a(this.n, 1, this.m, 0, null);
                            this.n += this.l;
                            this.i = 0;
                            this.h = (byte) 0;
                        }
                    } else {
                        vce.a();
                        return;
                    }
                } else {
                    int min2 = Math.min(z68Var.a(), 4 - this.i);
                    z68Var.k(this.i, min2, z68Var2.a);
                    int i2 = this.i + min2;
                    this.i = i2;
                    if (i2 >= 4) {
                        z68Var2.N(0);
                        int m = z68Var2.m();
                        ro7 ro7Var = this.b;
                        if (!ro7Var.a(m)) {
                            this.i = 0;
                            this.h = (byte) 1;
                        } else {
                            this.m = ro7Var.c;
                            if (!this.j) {
                                this.l = (ro7Var.g * 1000000) / ro7Var.d;
                                ct4 ct4Var = new ct4();
                                ct4Var.a = this.g;
                                ct4Var.r = sm7.n(this.e);
                                ct4Var.s = sm7.n(ro7Var.b);
                                ct4Var.t = 4096;
                                ct4Var.M = ro7Var.e;
                                ct4Var.O = ro7Var.d;
                                ct4Var.d = this.c;
                                ct4Var.f = this.d;
                                this.f.g(new dt4(ct4Var));
                                this.j = true;
                            }
                            z68Var2.N(0);
                            this.f.e(4, z68Var2);
                            this.h = (byte) 2;
                        }
                    }
                }
            } else {
                byte[] bArr = z68Var.a;
                int i3 = z68Var.b;
                int i4 = z68Var.c;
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
                            z68Var.N(i3 + 1);
                            this.k = false;
                            z68Var2.a[1] = bArr[i3];
                            this.i = 2;
                            this.h = (byte) 1;
                            break;
                        }
                        i3++;
                    } else {
                        z68Var.N(i4);
                        break;
                    }
                }
            }
        }
    }

    @Override
    public final void g() {
        this.h = (byte) 0;
        this.i = 0;
        this.k = false;
        this.n = -9223372036854775807L;
    }

    @Override
    public final void j(int i, long j) {
        this.n = j;
    }

    @Override
    public final void k(yb4 yb4Var, o1f o1fVar) {
        o1fVar.a();
        o1fVar.b();
        this.g = o1fVar.e;
        o1fVar.b();
        this.f = yb4Var.X0(o1fVar.d, 1);
    }

    @Override
    public final void h() {
    }

    @Override
    public final void i() {
    }
}
