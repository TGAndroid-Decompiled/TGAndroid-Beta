package defpackage;
public final class vm7 implements jx3 {
    public final r48 a;
    public final wm7 b;
    public final String c;
    public final int d;
    public final String e;
    public p9c f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public vm7(String str, int i, String str2) {
        r48 r48Var = new r48(4);
        this.a = r48Var;
        r48Var.a[0] = -1;
        this.b = new Object();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override
    public final void b(r48 r48Var) {
        boolean z;
        boolean z2;
        this.f.getClass();
        while (r48Var.a() > 0) {
            byte b = this.h;
            r48 r48Var2 = this.a;
            boolean z3 = true;
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        int min = Math.min(r48Var.a(), this.m - this.i);
                        this.f.e(min, r48Var);
                        int i = this.i + min;
                        this.i = i;
                        if (i >= this.m) {
                            if (this.n == -9223372036854775807L) {
                                z3 = false;
                            }
                            u4f.p(z3);
                            this.f.a(this.n, 1, this.m, 0, null);
                            this.n += this.l;
                            this.i = 0;
                            this.h = (byte) 0;
                        }
                    } else {
                        fpb.b();
                        return;
                    }
                } else {
                    int min2 = Math.min(r48Var.a(), 4 - this.i);
                    r48Var.k(this.i, min2, r48Var2.a);
                    int i2 = this.i + min2;
                    this.i = i2;
                    if (i2 >= 4) {
                        r48Var2.N(0);
                        int m = r48Var2.m();
                        wm7 wm7Var = this.b;
                        if (!wm7Var.a(m)) {
                            this.i = 0;
                            this.h = (byte) 1;
                        } else {
                            this.m = wm7Var.c;
                            if (!this.j) {
                                this.l = (wm7Var.g * 1000000) / wm7Var.d;
                                nr4 nr4Var = new nr4();
                                nr4Var.a = this.g;
                                nr4Var.r = al7.n(this.e);
                                nr4Var.s = al7.n(wm7Var.b);
                                nr4Var.t = 4096;
                                nr4Var.M = wm7Var.e;
                                nr4Var.O = wm7Var.d;
                                nr4Var.d = this.c;
                                nr4Var.f = this.d;
                                this.f.g(new or4(nr4Var));
                                this.j = true;
                            }
                            r48Var2.N(0);
                            this.f.e(4, r48Var2);
                            this.h = (byte) 2;
                        }
                    }
                }
            } else {
                byte[] bArr = r48Var.a;
                int i3 = r48Var.b;
                int i4 = r48Var.c;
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
                            r48Var.N(i3 + 1);
                            this.k = false;
                            r48Var2.a[1] = bArr[i3];
                            this.i = 2;
                            this.h = (byte) 1;
                            break;
                        }
                        i3++;
                    } else {
                        r48Var.N(i4);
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
    public final void h(ka4 ka4Var, eec eecVar) {
        eecVar.a();
        eecVar.b();
        this.g = eecVar.e;
        eecVar.b();
        this.f = ka4Var.a0(eecVar.d, 1);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void f() {
    }
}
