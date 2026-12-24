package defpackage;
public final class g9a implements mjc {
    public final f9a a;
    public final m88 b = new m88(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public g9a(f9a f9aVar) {
        this.a = f9aVar;
    }

    @Override
    public final void a(int i, m88 m88Var) {
        boolean z;
        int i2;
        boolean z2;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i2 = m88Var.b + m88Var.A();
        } else {
            i2 = -1;
        }
        if (this.f) {
            if (z) {
                this.f = false;
                m88Var.N(i2);
                this.d = 0;
            } else {
                return;
            }
        }
        while (m88Var.a() > 0) {
            int i3 = this.d;
            m88 m88Var2 = this.b;
            if (i3 < 3) {
                if (i3 == 0) {
                    int A = m88Var.A();
                    m88Var.N(m88Var.b - 1);
                    if (A == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(m88Var.a(), 3 - this.d);
                m88Var.k(this.d, min, m88Var2.a);
                int i4 = this.d + min;
                this.d = i4;
                if (i4 == 3) {
                    m88Var2.N(0);
                    m88Var2.M(3);
                    m88Var2.O(1);
                    int A2 = m88Var2.A();
                    int A3 = m88Var2.A();
                    if ((A2 & 128) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                    int i5 = (((A2 & 15) << 8) | A3) + 3;
                    this.c = i5;
                    byte[] bArr = m88Var2.a;
                    if (bArr.length < i5) {
                        m88Var2.c(Math.min(4098, Math.max(i5, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(m88Var.a(), this.c - this.d);
                m88Var.k(this.d, min2, m88Var2.a);
                int i6 = this.d + min2;
                this.d = i6;
                int i7 = this.c;
                if (i6 != i7) {
                    continue;
                } else {
                    if (this.e) {
                        if (spc.p(0, i7, -1, m88Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        m88Var2.M(this.c - 4);
                    } else {
                        m88Var2.M(i7);
                    }
                    m88Var2.N(0);
                    this.a.b(m88Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override
    public final void c(w5c w5cVar, bb4 bb4Var, ljc ljcVar) {
        this.a.c(w5cVar, bb4Var, ljcVar);
        this.f = true;
    }

    @Override
    public final void d() {
        this.f = true;
    }
}
