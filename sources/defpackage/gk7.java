package defpackage;
public final class gk7 implements fw3 {
    public final n08 a;
    public final hk7 b;
    public final String c;
    public final int d;
    public final String e;
    public y4c f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public gk7(String str, int i, String str2) {
        n08 n08Var = new n08(4);
        this.a = n08Var;
        n08Var.a[0] = -1;
        this.b = new Object();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override
    public final void b(n08 n08Var) {
        boolean z;
        boolean z2;
        this.f.getClass();
        while (n08Var.a() > 0) {
            byte b = this.h;
            n08 n08Var2 = this.a;
            boolean z3 = true;
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        int min = Math.min(n08Var.a(), this.m - this.i);
                        this.f.e(min, n08Var);
                        int i = this.i + min;
                        this.i = i;
                        if (i >= this.m) {
                            if (this.n == -9223372036854775807L) {
                                z3 = false;
                            }
                            kze.p(z3);
                            this.f.a(this.n, 1, this.m, 0, null);
                            this.n += this.l;
                            this.i = 0;
                            this.h = (byte) 0;
                        }
                    } else {
                        okb.c();
                        return;
                    }
                } else {
                    int min2 = Math.min(n08Var.a(), 4 - this.i);
                    n08Var.k(this.i, min2, n08Var2.a);
                    int i2 = this.i + min2;
                    this.i = i2;
                    if (i2 >= 4) {
                        n08Var2.N(0);
                        int m = n08Var2.m();
                        hk7 hk7Var = this.b;
                        if (!hk7Var.a(m)) {
                            this.i = 0;
                            this.h = (byte) 1;
                        } else {
                            this.m = hk7Var.c;
                            if (!this.j) {
                                this.l = (hk7Var.g * 1000000) / hk7Var.d;
                                mp4 mp4Var = new mp4();
                                mp4Var.a = this.g;
                                mp4Var.r = hi7.n(this.e);
                                mp4Var.s = hi7.n(hk7Var.b);
                                mp4Var.t = 4096;
                                mp4Var.M = hk7Var.e;
                                mp4Var.O = hk7Var.d;
                                mp4Var.d = this.c;
                                mp4Var.f = this.d;
                                this.f.g(new np4(mp4Var));
                                this.j = true;
                            }
                            n08Var2.N(0);
                            this.f.e(4, n08Var2);
                            this.h = (byte) 2;
                        }
                    }
                }
            } else {
                byte[] bArr = n08Var.a;
                int i3 = n08Var.b;
                int i4 = n08Var.c;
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
                            n08Var.N(i3 + 1);
                            this.k = false;
                            n08Var2.a[1] = bArr[i3];
                            this.i = 2;
                            this.h = (byte) 1;
                            break;
                        }
                        i3++;
                    } else {
                        n08Var.N(i4);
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
    public final void h(j94 j94Var, m9c m9cVar) {
        m9cVar.a();
        m9cVar.b();
        this.g = m9cVar.e;
        m9cVar.b();
        this.f = j94Var.e0(m9cVar.d, 1);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void f() {
    }
}
