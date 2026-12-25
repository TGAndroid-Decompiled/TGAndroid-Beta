package defpackage;
public final class kv7 implements d24 {
    public final yd8 a;
    public final lv7 b;
    public final String c;
    public final int d;
    public final String e;
    public llc f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public kv7(String str, int i, String str2) {
        yd8 yd8Var = new yd8(4);
        this.a = yd8Var;
        yd8Var.a[0] = -1;
        this.b = new Object();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override
    public final void a(yd8 yd8Var) {
        boolean z;
        boolean z2;
        this.f.getClass();
        while (yd8Var.a() > 0) {
            byte b = this.h;
            yd8 yd8Var2 = this.a;
            boolean z3 = true;
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        int min = Math.min(yd8Var.a(), this.m - this.i);
                        this.f.e(min, yd8Var);
                        int i = this.i + min;
                        this.i = i;
                        if (i >= this.m) {
                            if (this.n == -9223372036854775807L) {
                                z3 = false;
                            }
                            tjf.q(z3);
                            this.f.a(this.n, 1, this.m, 0, null);
                            this.n += this.l;
                            this.i = 0;
                            this.h = (byte) 0;
                        }
                    } else {
                        qac.e();
                        return;
                    }
                } else {
                    int min2 = Math.min(yd8Var.a(), 4 - this.i);
                    yd8Var.k(this.i, min2, yd8Var2.a);
                    int i2 = this.i + min2;
                    this.i = i2;
                    if (i2 >= 4) {
                        yd8Var2.N(0);
                        int m = yd8Var2.m();
                        lv7 lv7Var = this.b;
                        if (!lv7Var.a(m)) {
                            this.i = 0;
                            this.h = (byte) 1;
                        } else {
                            this.m = lv7Var.c;
                            if (!this.j) {
                                this.l = (lv7Var.g * 1000000) / lv7Var.d;
                                fx4 fx4Var = new fx4();
                                fx4Var.a = this.g;
                                fx4Var.r = lt7.n(this.e);
                                fx4Var.s = lt7.n(lv7Var.b);
                                fx4Var.t = 4096;
                                fx4Var.M = lv7Var.e;
                                fx4Var.O = lv7Var.d;
                                fx4Var.d = this.c;
                                fx4Var.f = this.d;
                                this.f.g(new gx4(fx4Var));
                                this.j = true;
                            }
                            yd8Var2.N(0);
                            this.f.e(4, yd8Var2);
                            this.h = (byte) 2;
                        }
                    }
                }
            } else {
                byte[] bArr = yd8Var.a;
                int i3 = yd8Var.b;
                int i4 = yd8Var.c;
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
                            yd8Var.N(i3 + 1);
                            this.k = false;
                            yd8Var2.a[1] = bArr[i3];
                            this.i = 2;
                            this.h = (byte) 1;
                            break;
                        }
                        i3++;
                    } else {
                        yd8Var.N(i4);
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
    public final void g(tf4 tf4Var, iqc iqcVar) {
        iqcVar.a();
        iqcVar.b();
        this.g = iqcVar.e;
        iqcVar.b();
        this.f = tf4Var.m1(iqcVar.d, 1);
    }

    @Override
    public final void d() {
    }

    @Override
    public final void e() {
    }
}
