package defpackage;
public final class g3a implements obc {
    public final f3a a;
    public final m28 b = new m28(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public g3a(f3a f3aVar) {
        this.a = f3aVar;
    }

    @Override
    public final void a(int i, m28 m28Var) {
        boolean z;
        int i2;
        boolean z2;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i2 = m28Var.b + m28Var.A();
        } else {
            i2 = -1;
        }
        if (this.f) {
            if (z) {
                this.f = false;
                m28Var.N(i2);
                this.d = 0;
            } else {
                return;
            }
        }
        while (m28Var.a() > 0) {
            int i3 = this.d;
            m28 m28Var2 = this.b;
            if (i3 < 3) {
                if (i3 == 0) {
                    int A = m28Var.A();
                    m28Var.N(m28Var.b - 1);
                    if (A == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(m28Var.a(), 3 - this.d);
                m28Var.k(this.d, min, m28Var2.a);
                int i4 = this.d + min;
                this.d = i4;
                if (i4 == 3) {
                    m28Var2.N(0);
                    m28Var2.M(3);
                    m28Var2.O(1);
                    int A2 = m28Var2.A();
                    int A3 = m28Var2.A();
                    if ((A2 & 128) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                    int i5 = (((A2 & 15) << 8) | A3) + 3;
                    this.c = i5;
                    byte[] bArr = m28Var2.a;
                    if (bArr.length < i5) {
                        m28Var2.c(Math.min(4098, Math.max(i5, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(m28Var.a(), this.c - this.d);
                m28Var.k(this.d, min2, m28Var2.a);
                int i6 = this.d + min2;
                this.d = i6;
                int i7 = this.c;
                if (i6 != i7) {
                    continue;
                } else {
                    if (this.e) {
                        if (jhc.p(0, i7, -1, m28Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        m28Var2.M(this.c - 4);
                    } else {
                        m28Var2.M(i7);
                    }
                    m28Var2.N(0);
                    this.a.b(m28Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override
    public final void c(xxb xxbVar, n94 n94Var, nbc nbcVar) {
        this.a.c(xxbVar, n94Var, nbcVar);
        this.f = true;
    }

    @Override
    public final void d() {
        this.f = true;
    }
}
