package defpackage;
public final class p5a implements fec {
    public final o5a a;
    public final r48 b = new r48(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public p5a(o5a o5aVar) {
        this.a = o5aVar;
    }

    @Override
    public final void a(int i, r48 r48Var) {
        boolean z;
        int i2;
        boolean z2;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i2 = r48Var.b + r48Var.A();
        } else {
            i2 = -1;
        }
        if (this.f) {
            if (z) {
                this.f = false;
                r48Var.N(i2);
                this.d = 0;
            } else {
                return;
            }
        }
        while (r48Var.a() > 0) {
            int i3 = this.d;
            r48 r48Var2 = this.b;
            if (i3 < 3) {
                if (i3 == 0) {
                    int A = r48Var.A();
                    r48Var.N(r48Var.b - 1);
                    if (A == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(r48Var.a(), 3 - this.d);
                r48Var.k(this.d, min, r48Var2.a);
                int i4 = this.d + min;
                this.d = i4;
                if (i4 == 3) {
                    r48Var2.N(0);
                    r48Var2.M(3);
                    r48Var2.O(1);
                    int A2 = r48Var2.A();
                    int A3 = r48Var2.A();
                    if ((A2 & 128) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                    int i5 = (((A2 & 15) << 8) | A3) + 3;
                    this.c = i5;
                    byte[] bArr = r48Var2.a;
                    if (bArr.length < i5) {
                        r48Var2.c(Math.min(4098, Math.max(i5, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(r48Var.a(), this.c - this.d);
                r48Var.k(this.d, min2, r48Var2.a);
                int i6 = this.d + min2;
                this.d = i6;
                int i7 = this.c;
                if (i6 != i7) {
                    continue;
                } else {
                    if (this.e) {
                        if (dkc.p(0, i7, -1, r48Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        r48Var2.M(this.c - 4);
                    } else {
                        r48Var2.M(i7);
                    }
                    r48Var2.N(0);
                    this.a.b(r48Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override
    public final void c(o0c o0cVar, ka4 ka4Var, eec eecVar) {
        this.a.c(o0cVar, ka4Var, eecVar);
        this.f = true;
    }

    @Override
    public final void d() {
        this.f = true;
    }
}
