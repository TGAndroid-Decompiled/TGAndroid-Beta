package defpackage;
public final class lj7 implements jv3 {
    public final b08 a;
    public final mj7 b;
    public final String c;
    public final int d;
    public final String e;
    public o4c f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public lj7(String str, int i, String str2) {
        b08 b08Var = new b08(4);
        this.a = b08Var;
        b08Var.a[0] = -1;
        this.b = new Object();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override
    public final void b(b08 b08Var) {
        boolean z;
        boolean z2;
        this.f.getClass();
        while (b08Var.a() > 0) {
            byte b = this.h;
            b08 b08Var2 = this.a;
            boolean z3 = true;
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        int min = Math.min(b08Var.a(), this.m - this.i);
                        this.f.e(min, b08Var);
                        int i = this.i + min;
                        this.i = i;
                        if (i >= this.m) {
                            if (this.n == -9223372036854775807L) {
                                z3 = false;
                            }
                            yye.p(z3);
                            this.f.a(this.n, 1, this.m, 0, null);
                            this.n += this.l;
                            this.i = 0;
                            this.h = (byte) 0;
                        }
                    } else {
                        wtb.g();
                        return;
                    }
                } else {
                    int min2 = Math.min(b08Var.a(), 4 - this.i);
                    b08Var.k(this.i, min2, b08Var2.a);
                    int i2 = this.i + min2;
                    this.i = i2;
                    if (i2 >= 4) {
                        b08Var2.N(0);
                        int m = b08Var2.m();
                        mj7 mj7Var = this.b;
                        if (!mj7Var.a(m)) {
                            this.i = 0;
                            this.h = (byte) 1;
                        } else {
                            this.m = mj7Var.c;
                            if (!this.j) {
                                this.l = (mj7Var.g * 1000000) / mj7Var.d;
                                hp4 hp4Var = new hp4();
                                hp4Var.a = this.g;
                                hp4Var.r = lh7.n(this.e);
                                hp4Var.s = lh7.n(mj7Var.b);
                                hp4Var.t = 4096;
                                hp4Var.M = mj7Var.e;
                                hp4Var.O = mj7Var.d;
                                hp4Var.d = this.c;
                                hp4Var.f = this.d;
                                this.f.g(new ip4(hp4Var));
                                this.j = true;
                            }
                            b08Var2.N(0);
                            this.f.e(4, b08Var2);
                            this.h = (byte) 2;
                        }
                    }
                }
            } else {
                byte[] bArr = b08Var.a;
                int i3 = b08Var.b;
                int i4 = b08Var.c;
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
                            b08Var.N(i3 + 1);
                            this.k = false;
                            b08Var2.a[1] = bArr[i3];
                            this.i = 2;
                            this.h = (byte) 1;
                            break;
                        }
                        i3++;
                    } else {
                        b08Var.N(i4);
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
    public final void h(p84 p84Var, b9c b9cVar) {
        b9cVar.a();
        b9cVar.b();
        this.g = b9cVar.e;
        b9cVar.b();
        this.f = p84Var.e0(b9cVar.d, 1);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void f() {
    }
}
