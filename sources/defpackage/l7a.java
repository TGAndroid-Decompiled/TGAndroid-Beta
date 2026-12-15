package defpackage;
public final class l7a implements ygc {
    public final k7a a;
    public final v68 b = new v68(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public l7a(k7a k7aVar) {
        this.a = k7aVar;
    }

    @Override
    public final void a(int i, v68 v68Var) {
        boolean z;
        int i2;
        boolean z2;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i2 = v68Var.b + v68Var.A();
        } else {
            i2 = -1;
        }
        if (this.f) {
            if (z) {
                this.f = false;
                v68Var.N(i2);
                this.d = 0;
            } else {
                return;
            }
        }
        while (v68Var.a() > 0) {
            int i3 = this.d;
            v68 v68Var2 = this.b;
            if (i3 < 3) {
                if (i3 == 0) {
                    int A = v68Var.A();
                    v68Var.N(v68Var.b - 1);
                    if (A == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(v68Var.a(), 3 - this.d);
                v68Var.k(this.d, min, v68Var2.a);
                int i4 = this.d + min;
                this.d = i4;
                if (i4 == 3) {
                    v68Var2.N(0);
                    v68Var2.M(3);
                    v68Var2.O(1);
                    int A2 = v68Var2.A();
                    int A3 = v68Var2.A();
                    if ((A2 & 128) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                    int i5 = (((A2 & 15) << 8) | A3) + 3;
                    this.c = i5;
                    byte[] bArr = v68Var2.a;
                    if (bArr.length < i5) {
                        v68Var2.c(Math.min(4098, Math.max(i5, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(v68Var.a(), this.c - this.d);
                v68Var.k(this.d, min2, v68Var2.a);
                int i6 = this.d + min2;
                this.d = i6;
                int i7 = this.c;
                if (i6 != i7) {
                    continue;
                } else {
                    if (this.e) {
                        if (smc.p(0, i7, -1, v68Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        v68Var2.M(this.c - 4);
                    } else {
                        v68Var2.M(i7);
                    }
                    v68Var2.N(0);
                    this.a.b(v68Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override
    public final void c(g3c g3cVar, eb4 eb4Var, xgc xgcVar) {
        this.a.c(g3cVar, eb4Var, xgcVar);
        this.f = true;
    }

    @Override
    public final void d() {
        this.f = true;
    }
}
