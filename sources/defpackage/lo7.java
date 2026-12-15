package defpackage;
public final class lo7 implements zx3 {
    public final p68 a;
    public final mo7 b;
    public final String c;
    public final int d;
    public final String e;
    public wbc f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public lo7(String str, int i, String str2) {
        p68 p68Var = new p68(4);
        this.a = p68Var;
        p68Var.a[0] = -1;
        this.b = new Object();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override
    public final void b(p68 p68Var) {
        boolean z;
        boolean z2;
        this.f.getClass();
        while (p68Var.a() > 0) {
            byte b = this.h;
            p68 p68Var2 = this.a;
            boolean z3 = true;
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        int min = Math.min(p68Var.a(), this.m - this.i);
                        this.f.e(min, p68Var);
                        int i = this.i + min;
                        this.i = i;
                        if (i >= this.m) {
                            if (this.n == -9223372036854775807L) {
                                z3 = false;
                            }
                            a7f.p(z3);
                            this.f.a(this.n, 1, this.m, 0, null);
                            this.n += this.l;
                            this.i = 0;
                            this.h = (byte) 0;
                        }
                    } else {
                        irb.a();
                        return;
                    }
                } else {
                    int min2 = Math.min(p68Var.a(), 4 - this.i);
                    p68Var.k(this.i, min2, p68Var2.a);
                    int i2 = this.i + min2;
                    this.i = i2;
                    if (i2 >= 4) {
                        p68Var2.N(0);
                        int m = p68Var2.m();
                        mo7 mo7Var = this.b;
                        if (!mo7Var.a(m)) {
                            this.i = 0;
                            this.h = (byte) 1;
                        } else {
                            this.m = mo7Var.c;
                            if (!this.j) {
                                this.l = (mo7Var.g * 1000000) / mo7Var.d;
                                es4 es4Var = new es4();
                                es4Var.a = this.g;
                                es4Var.r = qm7.n(this.e);
                                es4Var.s = qm7.n(mo7Var.b);
                                es4Var.t = 4096;
                                es4Var.M = mo7Var.e;
                                es4Var.O = mo7Var.d;
                                es4Var.d = this.c;
                                es4Var.f = this.d;
                                this.f.g(new fs4(es4Var));
                                this.j = true;
                            }
                            p68Var2.N(0);
                            this.f.e(4, p68Var2);
                            this.h = (byte) 2;
                        }
                    }
                }
            } else {
                byte[] bArr = p68Var.a;
                int i3 = p68Var.b;
                int i4 = p68Var.c;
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
                            p68Var.N(i3 + 1);
                            this.k = false;
                            p68Var2.a[1] = bArr[i3];
                            this.i = 2;
                            this.h = (byte) 1;
                            break;
                        }
                        i3++;
                    } else {
                        p68Var.N(i4);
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
    public final void h(bb4 bb4Var, mgc mgcVar) {
        mgcVar.a();
        mgcVar.b();
        this.g = mgcVar.e;
        mgcVar.b();
        this.f = bb4Var.m0(mgcVar.d, 1);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void f() {
    }
}
