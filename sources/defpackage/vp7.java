package defpackage;
public final class vp7 implements zy3 {
    public final r88 a;
    public final wp7 b;
    public final String c;
    public final int d;
    public final String e;
    public e0f f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public vp7(String str, int i, String str2) {
        r88 r88Var = new r88(4);
        this.a = r88Var;
        r88Var.a[0] = -1;
        this.b = new Object();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override
    public final void e(r88 r88Var) {
        boolean z;
        boolean z2;
        this.f.getClass();
        while (r88Var.a() > 0) {
            byte b = this.h;
            r88 r88Var2 = this.a;
            boolean z3 = true;
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        int min = Math.min(r88Var.a(), this.m - this.i);
                        this.f.e(min, r88Var);
                        int i = this.i + min;
                        this.i = i;
                        if (i >= this.m) {
                            if (this.n == -9223372036854775807L) {
                                z3 = false;
                            }
                            wyh.q(z3);
                            this.f.a(this.n, 1, this.m, 0, null);
                            this.n += this.l;
                            this.i = 0;
                            this.h = (byte) 0;
                        }
                    } else {
                        rfe.a();
                        return;
                    }
                } else {
                    int min2 = Math.min(r88Var.a(), 4 - this.i);
                    r88Var.k(this.i, min2, r88Var2.a);
                    int i2 = this.i + min2;
                    this.i = i2;
                    if (i2 >= 4) {
                        r88Var2.N(0);
                        int m = r88Var2.m();
                        wp7 wp7Var = this.b;
                        if (!wp7Var.a(m)) {
                            this.i = 0;
                            this.h = (byte) 1;
                        } else {
                            this.m = wp7Var.c;
                            if (!this.j) {
                                this.l = (wp7Var.g * 1000000) / wp7Var.d;
                                dt4 dt4Var = new dt4();
                                dt4Var.a = this.g;
                                dt4Var.r = xn7.n(this.e);
                                dt4Var.s = xn7.n(wp7Var.b);
                                dt4Var.t = 4096;
                                dt4Var.M = wp7Var.e;
                                dt4Var.O = wp7Var.d;
                                dt4Var.d = this.c;
                                dt4Var.f = this.d;
                                this.f.g(new et4(dt4Var));
                                this.j = true;
                            }
                            r88Var2.N(0);
                            this.f.e(4, r88Var2);
                            this.h = (byte) 2;
                        }
                    }
                }
            } else {
                byte[] bArr = r88Var.a;
                int i3 = r88Var.b;
                int i4 = r88Var.c;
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
                            r88Var.N(i3 + 1);
                            this.k = false;
                            r88Var2.a[1] = bArr[i3];
                            this.i = 2;
                            this.h = (byte) 1;
                            break;
                        }
                        i3++;
                    } else {
                        r88Var.N(i4);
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
    public final void k(zb4 zb4Var, g5f g5fVar) {
        g5fVar.a();
        g5fVar.b();
        this.g = g5fVar.e;
        g5fVar.b();
        this.f = zb4Var.Z0(g5fVar.d, 1);
    }

    @Override
    public final void h() {
    }

    @Override
    public final void i() {
    }
}
