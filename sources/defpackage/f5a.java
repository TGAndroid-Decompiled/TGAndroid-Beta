package defpackage;
public final class f5a implements zdc {
    public final e5a a;
    public final l48 b = new l48(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public f5a(e5a e5aVar) {
        this.a = e5aVar;
    }

    @Override
    public final void a(int i, l48 l48Var) {
        boolean z;
        int i2;
        boolean z2;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i2 = l48Var.b + l48Var.A();
        } else {
            i2 = -1;
        }
        if (this.f) {
            if (z) {
                this.f = false;
                l48Var.N(i2);
                this.d = 0;
            } else {
                return;
            }
        }
        while (l48Var.a() > 0) {
            int i3 = this.d;
            l48 l48Var2 = this.b;
            if (i3 < 3) {
                if (i3 == 0) {
                    int A = l48Var.A();
                    l48Var.N(l48Var.b - 1);
                    if (A == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(l48Var.a(), 3 - this.d);
                l48Var.k(this.d, min, l48Var2.a);
                int i4 = this.d + min;
                this.d = i4;
                if (i4 == 3) {
                    l48Var2.N(0);
                    l48Var2.M(3);
                    l48Var2.O(1);
                    int A2 = l48Var2.A();
                    int A3 = l48Var2.A();
                    if ((A2 & 128) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                    int i5 = (((A2 & 15) << 8) | A3) + 3;
                    this.c = i5;
                    byte[] bArr = l48Var2.a;
                    if (bArr.length < i5) {
                        l48Var2.c(Math.min(4098, Math.max(i5, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(l48Var.a(), this.c - this.d);
                l48Var.k(this.d, min2, l48Var2.a);
                int i6 = this.d + min2;
                this.d = i6;
                int i7 = this.c;
                if (i6 != i7) {
                    continue;
                } else {
                    if (this.e) {
                        if (wjc.p(0, i7, -1, l48Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        l48Var2.M(this.c - 4);
                    } else {
                        l48Var2.M(i7);
                    }
                    l48Var2.N(0);
                    this.a.b(l48Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override
    public final void c(h0c h0cVar, ga4 ga4Var, ydc ydcVar) {
        this.a.c(h0cVar, ga4Var, ydcVar);
        this.f = true;
    }

    @Override
    public final void d() {
        this.f = true;
    }
}
