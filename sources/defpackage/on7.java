package defpackage;
public final class on7 implements lx3 {
    public final o58 a;
    public final pn7 b;
    public final String c;
    public final int d;
    public final String e;
    public dac f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public on7(String str, int i, String str2) {
        o58 o58Var = new o58(4);
        this.a = o58Var;
        o58Var.a[0] = -1;
        this.b = new Object();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override
    public final void b(o58 o58Var) {
        boolean z;
        boolean z2;
        this.f.getClass();
        while (o58Var.a() > 0) {
            byte b = this.h;
            o58 o58Var2 = this.a;
            boolean z3 = true;
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        int min = Math.min(o58Var.a(), this.m - this.i);
                        this.f.e(min, o58Var);
                        int i = this.i + min;
                        this.i = i;
                        if (i >= this.m) {
                            if (this.n == -9223372036854775807L) {
                                z3 = false;
                            }
                            g5f.p(z3);
                            this.f.a(this.n, 1, this.m, 0, null);
                            this.n += this.l;
                            this.i = 0;
                            this.h = (byte) 0;
                        }
                    } else {
                        xpb.b();
                        return;
                    }
                } else {
                    int min2 = Math.min(o58Var.a(), 4 - this.i);
                    o58Var.k(this.i, min2, o58Var2.a);
                    int i2 = this.i + min2;
                    this.i = i2;
                    if (i2 >= 4) {
                        o58Var2.N(0);
                        int m = o58Var2.m();
                        pn7 pn7Var = this.b;
                        if (!pn7Var.a(m)) {
                            this.i = 0;
                            this.h = (byte) 1;
                        } else {
                            this.m = pn7Var.c;
                            if (!this.j) {
                                this.l = (pn7Var.g * 1000000) / pn7Var.d;
                                rr4 rr4Var = new rr4();
                                rr4Var.a = this.g;
                                rr4Var.r = tl7.n(this.e);
                                rr4Var.s = tl7.n(pn7Var.b);
                                rr4Var.t = 4096;
                                rr4Var.M = pn7Var.e;
                                rr4Var.O = pn7Var.d;
                                rr4Var.d = this.c;
                                rr4Var.f = this.d;
                                this.f.g(new sr4(rr4Var));
                                this.j = true;
                            }
                            o58Var2.N(0);
                            this.f.e(4, o58Var2);
                            this.h = (byte) 2;
                        }
                    }
                }
            } else {
                byte[] bArr = o58Var.a;
                int i3 = o58Var.b;
                int i4 = o58Var.c;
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
                            o58Var.N(i3 + 1);
                            this.k = false;
                            o58Var2.a[1] = bArr[i3];
                            this.i = 2;
                            this.h = (byte) 1;
                            break;
                        }
                        i3++;
                    } else {
                        o58Var.N(i4);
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
    public final void h(na4 na4Var, tec tecVar) {
        tecVar.a();
        tecVar.b();
        this.g = tecVar.e;
        tecVar.b();
        this.f = na4Var.o0(tecVar.d, 1);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void f() {
    }
}
