package defpackage;
public final class oo7 implements by3 {
    public final s68 a;
    public final po7 b;
    public final String c;
    public final int d;
    public final String e;
    public dcc f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public oo7(String str, int i, String str2) {
        s68 s68Var = new s68(4);
        this.a = s68Var;
        s68Var.a[0] = -1;
        this.b = new Object();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override
    public final void b(s68 s68Var) {
        boolean z;
        boolean z2;
        this.f.getClass();
        while (s68Var.a() > 0) {
            byte b = this.h;
            s68 s68Var2 = this.a;
            boolean z3 = true;
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        int min = Math.min(s68Var.a(), this.m - this.i);
                        this.f.e(min, s68Var);
                        int i = this.i + min;
                        this.i = i;
                        if (i >= this.m) {
                            if (this.n == -9223372036854775807L) {
                                z3 = false;
                            }
                            k7f.p(z3);
                            this.f.a(this.n, 1, this.m, 0, null);
                            this.n += this.l;
                            this.i = 0;
                            this.h = (byte) 0;
                        }
                    } else {
                        prb.a();
                        return;
                    }
                } else {
                    int min2 = Math.min(s68Var.a(), 4 - this.i);
                    s68Var.k(this.i, min2, s68Var2.a);
                    int i2 = this.i + min2;
                    this.i = i2;
                    if (i2 >= 4) {
                        s68Var2.N(0);
                        int m = s68Var2.m();
                        po7 po7Var = this.b;
                        if (!po7Var.a(m)) {
                            this.i = 0;
                            this.h = (byte) 1;
                        } else {
                            this.m = po7Var.c;
                            if (!this.j) {
                                this.l = (po7Var.g * 1000000) / po7Var.d;
                                gs4 gs4Var = new gs4();
                                gs4Var.a = this.g;
                                gs4Var.r = tm7.n(this.e);
                                gs4Var.s = tm7.n(po7Var.b);
                                gs4Var.t = 4096;
                                gs4Var.M = po7Var.e;
                                gs4Var.O = po7Var.d;
                                gs4Var.d = this.c;
                                gs4Var.f = this.d;
                                this.f.g(new hs4(gs4Var));
                                this.j = true;
                            }
                            s68Var2.N(0);
                            this.f.e(4, s68Var2);
                            this.h = (byte) 2;
                        }
                    }
                }
            } else {
                byte[] bArr = s68Var.a;
                int i3 = s68Var.b;
                int i4 = s68Var.c;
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
                            s68Var.N(i3 + 1);
                            this.k = false;
                            s68Var2.a[1] = bArr[i3];
                            this.i = 2;
                            this.h = (byte) 1;
                            break;
                        }
                        i3++;
                    } else {
                        s68Var.N(i4);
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
    public final void h(db4 db4Var, tgc tgcVar) {
        tgcVar.a();
        tgcVar.b();
        this.g = tgcVar.e;
        tgcVar.b();
        this.f = db4Var.m0(tgcVar.d, 1);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void f() {
    }
}
