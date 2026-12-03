package defpackage;
public abstract class th0 implements rl8 {
    public boolean E;
    public boolean F;
    public t37 H;
    public mf3 J;
    public final byte b;
    public ag9 d;
    public int e;
    public ol8 f;
    public rmb h;
    public byte n;
    public ky9 r;
    public er4[] s;
    public long w;
    public long x;
    public final Object a = new Object();
    public final em4 c = new em4((byte) 3, false);
    public long y = Long.MIN_VALUE;
    public wxb G = wxb.a;
    public long I = -9223372036854775807L;

    public th0(int i) {
        this.b = i;
    }

    public final int A(em4 em4Var, sb3 sb3Var, int i) {
        boolean z;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        ky9 ky9Var = this.r;
        ky9Var.getClass();
        int p = ky9Var.p(em4Var, sb3Var, i);
        if (p == -4) {
            if (sb3Var.isEndOfStream()) {
                if (!z) {
                    this.y = Long.MIN_VALUE;
                }
                if (this.E) {
                    return -4;
                }
                return -3;
            }
            long j = sb3Var.e + this.w;
            sb3Var.e = j;
            if (!z) {
                this.y = Math.max(this.y, j);
                return p;
            }
        } else if (p == -5) {
            er4 er4Var = (er4) em4Var.c;
            er4Var.getClass();
            long j2 = er4Var.y;
            if (j2 != Long.MAX_VALUE) {
                dr4 a = er4Var.a();
                a.x = j2 + this.w;
                em4Var.c = new er4(a);
            }
        }
        return p;
    }

    public abstract void B(long j, long j2);

    public final void C(er4[] er4VarArr, ky9 ky9Var, long j, long j2, t37 t37Var) {
        v2f.p(!this.E);
        this.r = ky9Var;
        this.H = t37Var;
        J();
        if (this.y == Long.MIN_VALUE) {
            this.y = j;
        }
        this.s = er4VarArr;
        this.w = j2;
        y(er4VarArr, j, j2, t37Var);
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

    public int G(er4 er4Var) {
        if ("application/x-camera-motion".equals(er4Var.t)) {
            return x07.a(4, 0, 0, 0);
        }
        return x07.a(0, 0, 0, 0);
    }

    public int H() {
        return 0;
    }

    public boolean I(long j) {
        return false;
    }

    public final void J() {
        t37 t37Var;
        if (!this.G.p() && (t37Var = this.H) != null) {
            int b = this.G.b(t37Var.a);
            if (b == -1) {
                this.I = -9223372036854775807L;
                return;
            }
            this.I = this.G.f(b, new txb(), false).d;
            int i = t37Var.b;
            if (i != -1) {
                this.I = ea.c.a(i).e[t37Var.c];
                return;
            }
            int i2 = t37Var.e;
            if (i2 != -1) {
                ea.c.a(i2).getClass();
                this.I = 0L;
                return;
            }
            return;
        }
        this.I = -9223372036854775807L;
    }

    public final defpackage.g84 e(java.lang.Throwable r11, defpackage.er4 r12, boolean r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.th0.e(java.lang.Throwable, er4, boolean, int):g84");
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

    public hq6 h() {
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
        mf3 mf3Var;
        synchronized (this.a) {
            mf3Var = this.J;
        }
        if (mf3Var != null) {
            mf3Var.g.getClass();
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

    public void y(er4[] er4VarArr, long j, long j2, t37 t37Var) {
    }
}
