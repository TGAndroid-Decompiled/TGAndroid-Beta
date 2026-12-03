package defpackage;
public abstract class sh0 implements ql8 {
    public boolean E;
    public boolean F;
    public r37 H;
    public lf3 J;
    public final byte b;
    public zf9 d;
    public int e;
    public nl8 f;
    public qmb h;
    public byte n;
    public jy9 r;
    public cr4[] s;
    public long w;
    public long x;
    public final Object a = new Object();
    public final dm4 c = new dm4((byte) 3, false);
    public long y = Long.MIN_VALUE;
    public wxb G = wxb.a;
    public long I = -9223372036854775807L;

    public sh0(int i) {
        this.b = i;
    }

    public final int A(dm4 dm4Var, rb3 rb3Var, int i) {
        boolean z;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        jy9 jy9Var = this.r;
        jy9Var.getClass();
        int p = jy9Var.p(dm4Var, rb3Var, i);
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
            cr4 cr4Var = (cr4) dm4Var.c;
            cr4Var.getClass();
            long j2 = cr4Var.y;
            if (j2 != Long.MAX_VALUE) {
                br4 a = cr4Var.a();
                a.x = j2 + this.w;
                dm4Var.c = new cr4(a);
            }
        }
        return p;
    }

    public abstract void B(long j, long j2);

    public final void C(cr4[] cr4VarArr, jy9 jy9Var, long j, long j2, r37 r37Var) {
        v2f.p(!this.E);
        this.r = jy9Var;
        this.H = r37Var;
        J();
        if (this.y == Long.MIN_VALUE) {
            this.y = j;
        }
        this.s = cr4VarArr;
        this.w = j2;
        y(cr4VarArr, j, j2, r37Var);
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
        jy9 jy9Var = this.r;
        jy9Var.getClass();
        return jy9Var.m(j - this.w);
    }

    public int G(cr4 cr4Var) {
        if ("application/x-camera-motion".equals(cr4Var.t)) {
            return my6.a(4, 0, 0, 0);
        }
        return my6.a(0, 0, 0, 0);
    }

    public int H() {
        return 0;
    }

    public boolean I(long j) {
        return false;
    }

    public final void J() {
        r37 r37Var;
        if (!this.G.p() && (r37Var = this.H) != null) {
            int b = this.G.b(r37Var.a);
            if (b == -1) {
                this.I = -9223372036854775807L;
                return;
            }
            this.I = this.G.f(b, new txb(), false).d;
            int i = r37Var.b;
            if (i != -1) {
                this.I = ea.c.a(i).e[r37Var.c];
                return;
            }
            int i2 = r37Var.e;
            if (i2 != -1) {
                ea.c.a(i2).getClass();
                this.I = 0L;
                return;
            }
            return;
        }
        this.I = -9223372036854775807L;
    }

    public final defpackage.f84 e(java.lang.Throwable r11, defpackage.cr4 r12, boolean r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sh0.e(java.lang.Throwable, cr4, boolean, int):f84");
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

    public fq6 h() {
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
        jy9 jy9Var = this.r;
        jy9Var.getClass();
        return jy9Var.i();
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

    public void y(cr4[] cr4VarArr, long j, long j2, r37 r37Var) {
    }
}
