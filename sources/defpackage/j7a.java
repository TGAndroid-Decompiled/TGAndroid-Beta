package defpackage;
public final class j7a implements wgc {
    public final i7a a;
    public final t68 b = new t68(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public j7a(i7a i7aVar) {
        this.a = i7aVar;
    }

    @Override
    public final void a(int i, t68 t68Var) {
        boolean z;
        int i2;
        boolean z2;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i2 = t68Var.b + t68Var.A();
        } else {
            i2 = -1;
        }
        if (this.f) {
            if (z) {
                this.f = false;
                t68Var.N(i2);
                this.d = 0;
            } else {
                return;
            }
        }
        while (t68Var.a() > 0) {
            int i3 = this.d;
            t68 t68Var2 = this.b;
            if (i3 < 3) {
                if (i3 == 0) {
                    int A = t68Var.A();
                    t68Var.N(t68Var.b - 1);
                    if (A == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(t68Var.a(), 3 - this.d);
                t68Var.k(this.d, min, t68Var2.a);
                int i4 = this.d + min;
                this.d = i4;
                if (i4 == 3) {
                    t68Var2.N(0);
                    t68Var2.M(3);
                    t68Var2.O(1);
                    int A2 = t68Var2.A();
                    int A3 = t68Var2.A();
                    if ((A2 & 128) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                    int i5 = (((A2 & 15) << 8) | A3) + 3;
                    this.c = i5;
                    byte[] bArr = t68Var2.a;
                    if (bArr.length < i5) {
                        t68Var2.c(Math.min(4098, Math.max(i5, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(t68Var.a(), this.c - this.d);
                t68Var.k(this.d, min2, t68Var2.a);
                int i6 = this.d + min2;
                this.d = i6;
                int i7 = this.c;
                if (i6 != i7) {
                    continue;
                } else {
                    if (this.e) {
                        if (pmc.p(0, i7, -1, t68Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        t68Var2.M(this.c - 4);
                    } else {
                        t68Var2.M(i7);
                    }
                    t68Var2.N(0);
                    this.a.b(t68Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override
    public final void c(e3c e3cVar, eb4 eb4Var, vgc vgcVar) {
        this.a.c(e3cVar, eb4Var, vgcVar);
        this.f = true;
    }

    @Override
    public final void d() {
        this.f = true;
    }
}
