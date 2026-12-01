package defpackage;
public final class nl7 implements jw3 {
    public final j28 a;
    public final ol7 b;
    public final String c;
    public final int d;
    public final String e;
    public x6c f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public nl7(String str, int i, String str2) {
        j28 j28Var = new j28(4);
        this.a = j28Var;
        j28Var.a[0] = -1;
        this.b = new Object();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override
    public final void b(j28 j28Var) {
        boolean z;
        boolean z2;
        this.f.getClass();
        while (j28Var.a() > 0) {
            byte b = this.h;
            j28 j28Var2 = this.a;
            boolean z3 = true;
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        int min = Math.min(j28Var.a(), this.m - this.i);
                        this.f.e(min, j28Var);
                        int i = this.i + min;
                        this.i = i;
                        if (i >= this.m) {
                            if (this.n == -9223372036854775807L) {
                                z3 = false;
                            }
                            u1f.p(z3);
                            this.f.a(this.n, 1, this.m, 0, null);
                            this.n += this.l;
                            this.i = 0;
                            this.h = (byte) 0;
                        }
                    } else {
                        nmb.c();
                        return;
                    }
                } else {
                    int min2 = Math.min(j28Var.a(), 4 - this.i);
                    j28Var.k(this.i, min2, j28Var2.a);
                    int i2 = this.i + min2;
                    this.i = i2;
                    if (i2 >= 4) {
                        j28Var2.N(0);
                        int m = j28Var2.m();
                        ol7 ol7Var = this.b;
                        if (!ol7Var.a(m)) {
                            this.i = 0;
                            this.h = (byte) 1;
                        } else {
                            this.m = ol7Var.c;
                            if (!this.j) {
                                this.l = (ol7Var.g * 1000000) / ol7Var.d;
                                iq4 iq4Var = new iq4();
                                iq4Var.a = this.g;
                                iq4Var.r = oj7.n(this.e);
                                iq4Var.s = oj7.n(ol7Var.b);
                                iq4Var.t = 4096;
                                iq4Var.M = ol7Var.e;
                                iq4Var.O = ol7Var.d;
                                iq4Var.d = this.c;
                                iq4Var.f = this.d;
                                this.f.g(new jq4(iq4Var));
                                this.j = true;
                            }
                            j28Var2.N(0);
                            this.f.e(4, j28Var2);
                            this.h = (byte) 2;
                        }
                    }
                }
            } else {
                byte[] bArr = j28Var.a;
                int i3 = j28Var.b;
                int i4 = j28Var.c;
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
                            j28Var.N(i3 + 1);
                            this.k = false;
                            j28Var2.a[1] = bArr[i3];
                            this.i = 2;
                            this.h = (byte) 1;
                            break;
                        }
                        i3++;
                    } else {
                        j28Var.N(i4);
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
    public final void h(m94 m94Var, kbc kbcVar) {
        kbcVar.a();
        kbcVar.b();
        this.g = kbcVar.e;
        kbcVar.b();
        this.f = m94Var.c0(kbcVar.d, 1);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void f() {
    }
}
