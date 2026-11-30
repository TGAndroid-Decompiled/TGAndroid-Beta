package defpackage;
public final class nk7 implements mv3 {
    public final i18 a;
    public final ok7 b;
    public final String c;
    public final int d;
    public final String e;
    public v5c f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public nk7(String str, int i, String str2) {
        i18 i18Var = new i18(4);
        this.a = i18Var;
        i18Var.a[0] = -1;
        this.b = new Object();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override
    public final void b(i18 i18Var) {
        boolean z;
        boolean z2;
        this.f.getClass();
        while (i18Var.a() > 0) {
            byte b = this.h;
            i18 i18Var2 = this.a;
            boolean z3 = true;
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        int min = Math.min(i18Var.a(), this.m - this.i);
                        this.f.e(min, i18Var);
                        int i = this.i + min;
                        this.i = i;
                        if (i >= this.m) {
                            if (this.n == -9223372036854775807L) {
                                z3 = false;
                            }
                            u0f.p(z3);
                            this.f.a(this.n, 1, this.m, 0, null);
                            this.n += this.l;
                            this.i = 0;
                            this.h = (byte) 0;
                        }
                    } else {
                        llb.c();
                        return;
                    }
                } else {
                    int min2 = Math.min(i18Var.a(), 4 - this.i);
                    i18Var.k(this.i, min2, i18Var2.a);
                    int i2 = this.i + min2;
                    this.i = i2;
                    if (i2 >= 4) {
                        i18Var2.N(0);
                        int m = i18Var2.m();
                        ok7 ok7Var = this.b;
                        if (!ok7Var.a(m)) {
                            this.i = 0;
                            this.h = (byte) 1;
                        } else {
                            this.m = ok7Var.c;
                            if (!this.j) {
                                this.l = (ok7Var.g * 1000000) / ok7Var.d;
                                mp4 mp4Var = new mp4();
                                mp4Var.a = this.g;
                                mp4Var.r = oi7.n(this.e);
                                mp4Var.s = oi7.n(ok7Var.b);
                                mp4Var.t = 4096;
                                mp4Var.M = ok7Var.e;
                                mp4Var.O = ok7Var.d;
                                mp4Var.d = this.c;
                                mp4Var.f = this.d;
                                this.f.g(new np4(mp4Var));
                                this.j = true;
                            }
                            i18Var2.N(0);
                            this.f.e(4, i18Var2);
                            this.h = (byte) 2;
                        }
                    }
                }
            } else {
                byte[] bArr = i18Var.a;
                int i3 = i18Var.b;
                int i4 = i18Var.c;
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
                            i18Var.N(i3 + 1);
                            this.k = false;
                            i18Var2.a[1] = bArr[i3];
                            this.i = 2;
                            this.h = (byte) 1;
                            break;
                        }
                        i3++;
                    } else {
                        i18Var.N(i4);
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
    public final void h(r84 r84Var, iac iacVar) {
        iacVar.a();
        iacVar.b();
        this.g = iacVar.e;
        iacVar.b();
        this.f = r84Var.e0(iacVar.d, 1);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void f() {
    }
}
