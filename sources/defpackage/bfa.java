package defpackage;
public final class bfa implements npc {
    public final afa a;
    public final jd8 b = new jd8(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public bfa(afa afaVar) {
        this.a = afaVar;
    }

    @Override
    public final void a(int i, jd8 jd8Var) {
        boolean z;
        int i2;
        boolean z2;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i2 = jd8Var.b + jd8Var.A();
        } else {
            i2 = -1;
        }
        if (this.f) {
            if (z) {
                this.f = false;
                jd8Var.N(i2);
                this.d = 0;
            } else {
                return;
            }
        }
        while (jd8Var.a() > 0) {
            int i3 = this.d;
            jd8 jd8Var2 = this.b;
            if (i3 < 3) {
                if (i3 == 0) {
                    int A = jd8Var.A();
                    jd8Var.N(jd8Var.b - 1);
                    if (A == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(jd8Var.a(), 3 - this.d);
                jd8Var.k(this.d, min, jd8Var2.a);
                int i4 = this.d + min;
                this.d = i4;
                if (i4 == 3) {
                    jd8Var2.N(0);
                    jd8Var2.M(3);
                    jd8Var2.O(1);
                    int A2 = jd8Var2.A();
                    int A3 = jd8Var2.A();
                    if ((A2 & 128) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                    int i5 = (((A2 & 15) << 8) | A3) + 3;
                    this.c = i5;
                    byte[] bArr = jd8Var2.a;
                    if (bArr.length < i5) {
                        jd8Var2.c(Math.min(4098, Math.max(i5, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(jd8Var.a(), this.c - this.d);
                jd8Var.k(this.d, min2, jd8Var2.a);
                int i6 = this.d + min2;
                this.d = i6;
                int i7 = this.c;
                if (i6 != i7) {
                    continue;
                } else {
                    if (this.e) {
                        if (ovc.q(0, i7, -1, jd8Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        jd8Var2.M(this.c - 4);
                    } else {
                        jd8Var2.M(i7);
                    }
                    jd8Var2.N(0);
                    this.a.b(jd8Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override
    public final void c(pbc pbcVar, re4 re4Var, mpc mpcVar) {
        this.a.c(pbcVar, re4Var, mpcVar);
        this.f = true;
    }

    @Override
    public final void d() {
        this.f = true;
    }
}
