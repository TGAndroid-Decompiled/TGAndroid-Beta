package defpackage;
public final class pm7 implements fx3 {
    public final l48 a;
    public final qm7 b;
    public final String c;
    public final int d;
    public final String e;
    public j9c f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public pm7(String str, int i, String str2) {
        l48 l48Var = new l48(4);
        this.a = l48Var;
        l48Var.a[0] = -1;
        this.b = new Object();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override
    public final void b(l48 l48Var) {
        boolean z;
        boolean z2;
        this.f.getClass();
        while (l48Var.a() > 0) {
            byte b = this.h;
            l48 l48Var2 = this.a;
            boolean z3 = true;
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        int min = Math.min(l48Var.a(), this.m - this.i);
                        this.f.e(min, l48Var);
                        int i = this.i + min;
                        this.i = i;
                        if (i >= this.m) {
                            if (this.n == -9223372036854775807L) {
                                z3 = false;
                            }
                            q4f.p(z3);
                            this.f.a(this.n, 1, this.m, 0, null);
                            this.n += this.l;
                            this.i = 0;
                            this.h = (byte) 0;
                        }
                    } else {
                        xob.b();
                        return;
                    }
                } else {
                    int min2 = Math.min(l48Var.a(), 4 - this.i);
                    l48Var.k(this.i, min2, l48Var2.a);
                    int i2 = this.i + min2;
                    this.i = i2;
                    if (i2 >= 4) {
                        l48Var2.N(0);
                        int m = l48Var2.m();
                        qm7 qm7Var = this.b;
                        if (!qm7Var.a(m)) {
                            this.i = 0;
                            this.h = (byte) 1;
                        } else {
                            this.m = qm7Var.c;
                            if (!this.j) {
                                this.l = (qm7Var.g * 1000000) / qm7Var.d;
                                lr4 lr4Var = new lr4();
                                lr4Var.a = this.g;
                                lr4Var.r = uk7.n(this.e);
                                lr4Var.s = uk7.n(qm7Var.b);
                                lr4Var.t = 4096;
                                lr4Var.M = qm7Var.e;
                                lr4Var.O = qm7Var.d;
                                lr4Var.d = this.c;
                                lr4Var.f = this.d;
                                this.f.g(new mr4(lr4Var));
                                this.j = true;
                            }
                            l48Var2.N(0);
                            this.f.e(4, l48Var2);
                            this.h = (byte) 2;
                        }
                    }
                }
            } else {
                byte[] bArr = l48Var.a;
                int i3 = l48Var.b;
                int i4 = l48Var.c;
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
                            l48Var.N(i3 + 1);
                            this.k = false;
                            l48Var2.a[1] = bArr[i3];
                            this.i = 2;
                            this.h = (byte) 1;
                            break;
                        }
                        i3++;
                    } else {
                        l48Var.N(i4);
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
    public final void h(ga4 ga4Var, ydc ydcVar) {
        ydcVar.a();
        ydcVar.b();
        this.g = ydcVar.e;
        ydcVar.b();
        this.f = ga4Var.e0(ydcVar.d, 1);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void f() {
    }
}
