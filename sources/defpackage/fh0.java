package defpackage;
public abstract class fh0 implements zk8 {
    public boolean E;
    public boolean F;
    public z27 H;
    public se3 J;
    public final byte b;
    public jf9 d;
    public int e;
    public wk8 f;
    public xlb h;
    public byte n;
    public tx9 r;
    public kq4[] s;
    public long w;
    public long x;
    public final Object a = new Object();
    public final jl4 c = new jl4((byte) 3, false);
    public long y = Long.MIN_VALUE;
    public cxb G = cxb.a;
    public long I = -9223372036854775807L;

    public fh0(int i) {
        this.b = i;
    }

    public final int A(jl4 jl4Var, ya3 ya3Var, int i) {
        boolean z;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        tx9 tx9Var = this.r;
        tx9Var.getClass();
        int p = tx9Var.p(jl4Var, ya3Var, i);
        if (p == -4) {
            if (ya3Var.isEndOfStream()) {
                if (!z) {
                    this.y = Long.MIN_VALUE;
                }
                if (this.E) {
                    return -4;
                }
                return -3;
            }
            long j = ya3Var.e + this.w;
            ya3Var.e = j;
            if (!z) {
                this.y = Math.max(this.y, j);
                return p;
            }
        } else if (p == -5) {
            kq4 kq4Var = (kq4) jl4Var.c;
            kq4Var.getClass();
            long j2 = kq4Var.y;
            if (j2 != Long.MAX_VALUE) {
                jq4 a = kq4Var.a();
                a.x = j2 + this.w;
                jl4Var.c = new kq4(a);
            }
        }
        return p;
    }

    public abstract void B(long j, long j2);

    public final void C(kq4[] kq4VarArr, tx9 tx9Var, long j, long j2, z27 z27Var) {
        x1f.p(!this.E);
        this.r = tx9Var;
        this.H = z27Var;
        J();
        if (this.y == Long.MIN_VALUE) {
            this.y = j;
        }
        this.s = kq4VarArr;
        this.w = j2;
        y(kq4VarArr, j, j2, z27Var);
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
        tx9 tx9Var = this.r;
        tx9Var.getClass();
        return tx9Var.m(j - this.w);
    }

    public int G(kq4 kq4Var) {
        if ("application/x-camera-motion".equals(kq4Var.t)) {
            return sw6.a(4, 0, 0, 0);
        }
        return sw6.a(0, 0, 0, 0);
    }

    public int H() {
        return 0;
    }

    public boolean I(long j) {
        return false;
    }

    public final void J() {
        z27 z27Var;
        if (!this.G.p() && (z27Var = this.H) != null) {
            int b = this.G.b(z27Var.a);
            if (b == -1) {
                this.I = -9223372036854775807L;
                return;
            }
            this.I = this.G.f(b, new zwb(), false).d;
            int i = z27Var.b;
            if (i != -1) {
                this.I = da.c.a(i).e[z27Var.c];
                return;
            }
            int i2 = z27Var.e;
            if (i2 != -1) {
                da.c.a(i2).getClass();
                this.I = 0L;
                return;
            }
            return;
        }
        this.I = -9223372036854775807L;
    }

    public final defpackage.l74 e(java.lang.Throwable r11, defpackage.kq4 r12, boolean r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fh0.e(java.lang.Throwable, kq4, boolean, int):l74");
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

    public np6 h() {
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
        tx9 tx9Var = this.r;
        tx9Var.getClass();
        return tx9Var.i();
    }

    public abstract void q();

    public abstract void s(long j, boolean z, boolean z2);

    public final void u() {
        se3 se3Var;
        synchronized (this.a) {
            se3Var = this.J;
        }
        if (se3Var != null) {
            se3Var.g.getClass();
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

    public void y(kq4[] kq4VarArr, long j, long j2, z27 z27Var) {
    }
}
