package defpackage;
public final class uv7 implements z14 {
    public final te8 a;
    public final vv7 b;
    public final String c;
    public final int d;
    public final String e;
    public z5e f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public uv7(String str, int i, String str2) {
        te8 te8Var = new te8(4);
        this.a = te8Var;
        te8Var.a[0] = -1;
        this.b = new Object();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override
    public final void a(te8 te8Var) {
        boolean z;
        boolean z2;
        this.f.getClass();
        while (te8Var.a() > 0) {
            byte b = this.h;
            te8 te8Var2 = this.a;
            boolean z3 = true;
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        int min = Math.min(te8Var.a(), this.m - this.i);
                        this.f.e(min, te8Var);
                        int i = this.i + min;
                        this.i = i;
                        if (i >= this.m) {
                            if (this.n == -9223372036854775807L) {
                                z3 = false;
                            }
                            i4h.q(z3);
                            this.f.a(this.n, 1, this.m, 0, null);
                            this.n += this.l;
                            this.i = 0;
                            this.h = (byte) 0;
                        }
                    } else {
                        dld.a();
                        return;
                    }
                } else {
                    int min2 = Math.min(te8Var.a(), 4 - this.i);
                    te8Var.k(this.i, min2, te8Var2.a);
                    int i2 = this.i + min2;
                    this.i = i2;
                    if (i2 >= 4) {
                        te8Var2.N(0);
                        int m = te8Var2.m();
                        vv7 vv7Var = this.b;
                        if (!vv7Var.a(m)) {
                            this.i = 0;
                            this.h = (byte) 1;
                        } else {
                            this.m = vv7Var.c;
                            if (!this.j) {
                                this.l = (vv7Var.g * 1000000) / vv7Var.d;
                                bx4 bx4Var = new bx4();
                                bx4Var.a = this.g;
                                bx4Var.r = vt7.n(this.e);
                                bx4Var.s = vt7.n(vv7Var.b);
                                bx4Var.t = 4096;
                                bx4Var.M = vv7Var.e;
                                bx4Var.O = vv7Var.d;
                                bx4Var.d = this.c;
                                bx4Var.f = this.d;
                                this.f.g(new cx4(bx4Var));
                                this.j = true;
                            }
                            te8Var2.N(0);
                            this.f.e(4, te8Var2);
                            this.h = (byte) 2;
                        }
                    }
                }
            } else {
                byte[] bArr = te8Var.a;
                int i3 = te8Var.b;
                int i4 = te8Var.c;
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
                            te8Var.N(i3 + 1);
                            this.k = false;
                            te8Var2.a[1] = bArr[i3];
                            this.i = 2;
                            this.h = (byte) 1;
                            break;
                        }
                        i3++;
                    } else {
                        te8Var.N(i4);
                        break;
                    }
                }
            }
        }
    }

    @Override
    public final void c() {
        this.h = (byte) 0;
        this.i = 0;
        this.k = false;
        this.n = -9223372036854775807L;
    }

    @Override
    public final void f(int i, long j) {
        this.n = j;
    }

    @Override
    public final void g(of4 of4Var, vae vaeVar) {
        vaeVar.a();
        vaeVar.b();
        this.g = vaeVar.e;
        vaeVar.b();
        this.f = of4Var.E0(vaeVar.d, 1);
    }

    @Override
    public final void d() {
    }

    @Override
    public final void e() {
    }
}
