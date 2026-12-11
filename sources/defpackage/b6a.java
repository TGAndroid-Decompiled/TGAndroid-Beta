package defpackage;
public final class b6a implements uec {
    public final a6a a;
    public final o58 b = new o58(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public b6a(a6a a6aVar) {
        this.a = a6aVar;
    }

    @Override
    public final void a(int i, o58 o58Var) {
        boolean z;
        int i2;
        boolean z2;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i2 = o58Var.b + o58Var.A();
        } else {
            i2 = -1;
        }
        if (this.f) {
            if (z) {
                this.f = false;
                o58Var.N(i2);
                this.d = 0;
            } else {
                return;
            }
        }
        while (o58Var.a() > 0) {
            int i3 = this.d;
            o58 o58Var2 = this.b;
            if (i3 < 3) {
                if (i3 == 0) {
                    int A = o58Var.A();
                    o58Var.N(o58Var.b - 1);
                    if (A == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(o58Var.a(), 3 - this.d);
                o58Var.k(this.d, min, o58Var2.a);
                int i4 = this.d + min;
                this.d = i4;
                if (i4 == 3) {
                    o58Var2.N(0);
                    o58Var2.M(3);
                    o58Var2.O(1);
                    int A2 = o58Var2.A();
                    int A3 = o58Var2.A();
                    if ((A2 & 128) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                    int i5 = (((A2 & 15) << 8) | A3) + 3;
                    this.c = i5;
                    byte[] bArr = o58Var2.a;
                    if (bArr.length < i5) {
                        o58Var2.c(Math.min(4098, Math.max(i5, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(o58Var.a(), this.c - this.d);
                o58Var.k(this.d, min2, o58Var2.a);
                int i6 = this.d + min2;
                this.d = i6;
                int i7 = this.c;
                if (i6 != i7) {
                    continue;
                } else {
                    if (this.e) {
                        if (nkc.p(0, i7, -1, o58Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        o58Var2.M(this.c - 4);
                    } else {
                        o58Var2.M(i7);
                    }
                    o58Var2.N(0);
                    this.a.b(o58Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override
    public final void c(d1c d1cVar, na4 na4Var, tec tecVar) {
        this.a.c(d1cVar, na4Var, tecVar);
        this.f = true;
    }

    @Override
    public final void d() {
        this.f = true;
    }
}
