package defpackage;
public final class j6a implements zec {
    public final i6a a;
    public final z58 b = new z58(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public j6a(i6a i6aVar) {
        this.a = i6aVar;
    }

    @Override
    public final void a(int i, z58 z58Var) {
        boolean z;
        int i2;
        boolean z2;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i2 = z58Var.b + z58Var.A();
        } else {
            i2 = -1;
        }
        if (this.f) {
            if (z) {
                this.f = false;
                z58Var.N(i2);
                this.d = 0;
            } else {
                return;
            }
        }
        while (z58Var.a() > 0) {
            int i3 = this.d;
            z58 z58Var2 = this.b;
            if (i3 < 3) {
                if (i3 == 0) {
                    int A = z58Var.A();
                    z58Var.N(z58Var.b - 1);
                    if (A == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(z58Var.a(), 3 - this.d);
                z58Var.k(this.d, min, z58Var2.a);
                int i4 = this.d + min;
                this.d = i4;
                if (i4 == 3) {
                    z58Var2.N(0);
                    z58Var2.M(3);
                    z58Var2.O(1);
                    int A2 = z58Var2.A();
                    int A3 = z58Var2.A();
                    if ((A2 & 128) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                    int i5 = (((A2 & 15) << 8) | A3) + 3;
                    this.c = i5;
                    byte[] bArr = z58Var2.a;
                    if (bArr.length < i5) {
                        z58Var2.c(Math.min(4098, Math.max(i5, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(z58Var.a(), this.c - this.d);
                z58Var.k(this.d, min2, z58Var2.a);
                int i6 = this.d + min2;
                this.d = i6;
                int i7 = this.c;
                if (i6 != i7) {
                    continue;
                } else {
                    if (this.e) {
                        if (wkc.p(0, i7, -1, z58Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        z58Var2.M(this.c - 4);
                    } else {
                        z58Var2.M(i7);
                    }
                    z58Var2.N(0);
                    this.a.b(z58Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override
    public final void c(i1c i1cVar, oa4 oa4Var, yec yecVar) {
        this.a.c(i1cVar, oa4Var, yecVar);
        this.f = true;
    }

    @Override
    public final void d() {
        this.f = true;
    }
}
