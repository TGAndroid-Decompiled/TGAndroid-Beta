package defpackage;
public final class f1a implements n9c {
    public final e1a a;
    public final n08 b = new n08(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public f1a(e1a e1aVar) {
        this.a = e1aVar;
    }

    @Override
    public final void a(int i, n08 n08Var) {
        boolean z;
        int i2;
        boolean z2;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i2 = n08Var.b + n08Var.A();
        } else {
            i2 = -1;
        }
        if (this.f) {
            if (z) {
                this.f = false;
                n08Var.N(i2);
                this.d = 0;
            } else {
                return;
            }
        }
        while (n08Var.a() > 0) {
            int i3 = this.d;
            n08 n08Var2 = this.b;
            if (i3 < 3) {
                if (i3 == 0) {
                    int A = n08Var.A();
                    n08Var.N(n08Var.b - 1);
                    if (A == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(n08Var.a(), 3 - this.d);
                n08Var.k(this.d, min, n08Var2.a);
                int i4 = this.d + min;
                this.d = i4;
                if (i4 == 3) {
                    n08Var2.N(0);
                    n08Var2.M(3);
                    n08Var2.O(1);
                    int A2 = n08Var2.A();
                    int A3 = n08Var2.A();
                    if ((A2 & 128) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                    int i5 = (((A2 & 15) << 8) | A3) + 3;
                    this.c = i5;
                    byte[] bArr = n08Var2.a;
                    if (bArr.length < i5) {
                        n08Var2.c(Math.min(4098, Math.max(i5, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(n08Var.a(), this.c - this.d);
                n08Var.k(this.d, min2, n08Var2.a);
                int i6 = this.d + min2;
                this.d = i6;
                int i7 = this.c;
                if (i6 != i7) {
                    continue;
                } else {
                    if (this.e) {
                        if (ifc.p(0, i7, -1, n08Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        n08Var2.M(this.c - 4);
                    } else {
                        n08Var2.M(i7);
                    }
                    n08Var2.N(0);
                    this.a.b(n08Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override
    public final void c(wvb wvbVar, j94 j94Var, m9c m9cVar) {
        this.a.c(wvbVar, j94Var, m9cVar);
        this.f = true;
    }

    @Override
    public final void d() {
        this.f = true;
    }
}
