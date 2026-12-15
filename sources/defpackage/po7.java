package defpackage;
public final class po7 implements cy3 {
    public final t68 a;
    public final qo7 b;
    public final String c;
    public final int d;
    public final String e;
    public fcc f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public po7(String str, int i, String str2) {
        t68 t68Var = new t68(4);
        this.a = t68Var;
        t68Var.a[0] = -1;
        this.b = new Object();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override
    public final void b(t68 t68Var) {
        boolean z;
        boolean z2;
        this.f.getClass();
        while (t68Var.a() > 0) {
            byte b = this.h;
            t68 t68Var2 = this.a;
            boolean z3 = true;
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        int min = Math.min(t68Var.a(), this.m - this.i);
                        this.f.e(min, t68Var);
                        int i = this.i + min;
                        this.i = i;
                        if (i >= this.m) {
                            if (this.n == -9223372036854775807L) {
                                z3 = false;
                            }
                            m7f.p(z3);
                            this.f.a(this.n, 1, this.m, 0, null);
                            this.n += this.l;
                            this.i = 0;
                            this.h = (byte) 0;
                        }
                    } else {
                        trb.a();
                        return;
                    }
                } else {
                    int min2 = Math.min(t68Var.a(), 4 - this.i);
                    t68Var.k(this.i, min2, t68Var2.a);
                    int i2 = this.i + min2;
                    this.i = i2;
                    if (i2 >= 4) {
                        t68Var2.N(0);
                        int m = t68Var2.m();
                        qo7 qo7Var = this.b;
                        if (!qo7Var.a(m)) {
                            this.i = 0;
                            this.h = (byte) 1;
                        } else {
                            this.m = qo7Var.c;
                            if (!this.j) {
                                this.l = (qo7Var.g * 1000000) / qo7Var.d;
                                hs4 hs4Var = new hs4();
                                hs4Var.a = this.g;
                                hs4Var.r = um7.n(this.e);
                                hs4Var.s = um7.n(qo7Var.b);
                                hs4Var.t = 4096;
                                hs4Var.M = qo7Var.e;
                                hs4Var.O = qo7Var.d;
                                hs4Var.d = this.c;
                                hs4Var.f = this.d;
                                this.f.g(new is4(hs4Var));
                                this.j = true;
                            }
                            t68Var2.N(0);
                            this.f.e(4, t68Var2);
                            this.h = (byte) 2;
                        }
                    }
                }
            } else {
                byte[] bArr = t68Var.a;
                int i3 = t68Var.b;
                int i4 = t68Var.c;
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
                            t68Var.N(i3 + 1);
                            this.k = false;
                            t68Var2.a[1] = bArr[i3];
                            this.i = 2;
                            this.h = (byte) 1;
                            break;
                        }
                        i3++;
                    } else {
                        t68Var.N(i4);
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
    public final void h(eb4 eb4Var, vgc vgcVar) {
        vgcVar.a();
        vgcVar.b();
        this.g = vgcVar.e;
        vgcVar.b();
        this.f = eb4Var.m0(vgcVar.d, 1);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void f() {
    }
}
