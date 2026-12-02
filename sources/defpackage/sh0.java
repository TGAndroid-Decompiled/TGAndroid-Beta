package defpackage;
public abstract class sh0 implements rl8 {
    public boolean E;
    public boolean F;
    public s37 H;
    public lf3 J;
    public final byte b;
    public ag9 d;
    public int e;
    public ol8 f;
    public rmb h;
    public byte n;
    public ky9 r;
    public dr4[] s;
    public long w;
    public long x;
    public final Object a = new Object();
    public final em4 c = new em4((byte) 3, false);
    public long y = Long.MIN_VALUE;
    public xxb G = xxb.a;
    public long I = -9223372036854775807L;

    public sh0(int i) {
        this.b = i;
    }

    public final int A(em4 em4Var, rb3 rb3Var, int i) {
        boolean z;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        ky9 ky9Var = this.r;
        ky9Var.getClass();
        int p = ky9Var.p(em4Var, rb3Var, i);
        if (p == -4) {
            if (rb3Var.isEndOfStream()) {
                if (!z) {
                    this.y = Long.MIN_VALUE;
                }
                if (this.E) {
                    return -4;
                }
                return -3;
            }
            long j = rb3Var.e + this.w;
            rb3Var.e = j;
            if (!z) {
                this.y = Math.max(this.y, j);
                return p;
            }
        } else if (p == -5) {
            dr4 dr4Var = (dr4) em4Var.c;
            dr4Var.getClass();
            long j2 = dr4Var.y;
            if (j2 != Long.MAX_VALUE) {
                cr4 a = dr4Var.a();
                a.x = j2 + this.w;
                em4Var.c = new dr4(a);
            }
        }
        return p;
    }

    public abstract void B(long j, long j2);

    public final void C(dr4[] dr4VarArr, ky9 ky9Var, long j, long j2, s37 s37Var) {
        w2f.p(!this.E);
        this.r = ky9Var;
        this.H = s37Var;
        J();
        if (this.y == Long.MIN_VALUE) {
            this.y = j;
        }
        this.s = dr4VarArr;
        this.w = j2;
        y(dr4VarArr, j, j2, s37Var);
    }

    public final void D(long j, boolean z, boolean z2) {
        this.E = false;
        this.x = j;
        this.y = j;
        if (!z2) {
            if (F(j) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        s(j, z, z2);
    }

    public final int F(long j) {
        ky9 ky9Var = this.r;
        ky9Var.getClass();
        return ky9Var.m(j - this.w);
    }

    public int G(dr4 dr4Var) {
        if ("application/x-camera-motion".equals(dr4Var.t)) {
            return ny6.a(4, 0, 0, 0);
        }
        return ny6.a(0, 0, 0, 0);
    }

    public int H() {
        return 0;
    }

    public boolean I(long j) {
        return false;
    }

    public final void J() {
        s37 s37Var;
        if (!this.G.p() && (s37Var = this.H) != null) {
            int b = this.G.b(s37Var.a);
            if (b == -1) {
                this.I = -9223372036854775807L;
                return;
            }
            this.I = this.G.f(b, new uxb(), false).d;
            int i = s37Var.b;
            if (i != -1) {
                this.I = ea.c.a(i).e[s37Var.c];
                return;
            }
            int i2 = s37Var.e;
            if (i2 != -1) {
                ea.c.a(i2).getClass();
                this.I = 0L;
                return;
            }
            return;
        }
        this.I = -9223372036854775807L;
    }

    public final defpackage.f84 e(java.lang.Throwable r11, defpackage.dr4 r12, boolean r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sh0.e(java.lang.Throwable, dr4, boolean, int):f84");
    }

    public long g(long j, long j2) {
        if (this.n == 1) {
            if (o() || n()) {
                return 1000000L;
            }
            return 10000L;
        }
        return 10000L;
    }

    public gq6 h() {
        return null;
    }

    public String l() {
        return "CameraMotionRenderer";
    }

    public final boolean m() {
        if (this.y == Long.MIN_VALUE) {
            return true;
        }
        return false;
    }

    public boolean n() {
        return m();
    }

    public boolean o() {
        return true;
    }

    public final boolean p() {
        if (m()) {
            return this.E;
        }
        ky9 ky9Var = this.r;
        ky9Var.getClass();
        return ky9Var.i();
    }

    public abstract void q();

    public abstract void s(long j, boolean z, boolean z2);

    public final void u() {
        lf3 lf3Var;
        synchronized (this.a) {
            lf3Var = this.J;
        }
        if (lf3Var != null) {
            lf3Var.g.getClass();
        }
    }

    public void f() {
    }

    public void t() {
    }

    public void v() {
    }

    public void w() {
    }

    public void x() {
    }

    public void z() {
    }

    public void E(float f, float f2) {
    }

    @Override
    public void d(int i, Object obj) {
    }

    public void r(boolean z, boolean z2) {
    }

    public void y(dr4[] dr4VarArr, long j, long j2, s37 s37Var) {
    }
}
