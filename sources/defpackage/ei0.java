package defpackage;
public abstract class ei0 implements cp8 {
    public boolean E;
    public boolean F;
    public w57 H;
    public hg3 J;
    public final byte b;
    public mj9 d;
    public int e;
    public zo8 f;
    public pqb h;
    public byte n;
    public u1a r;
    public fs4[] s;
    public long w;
    public long x;
    public final Object a = new Object();
    public final oq4 c = new oq4((byte) 2);
    public long y = Long.MIN_VALUE;
    public a2c G = a2c.a;
    public long I = -9223372036854775807L;

    public ei0(int i) {
        this.b = i;
    }

    public final int A(oq4 oq4Var, nc3 nc3Var, int i) {
        boolean z;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        u1a u1aVar = this.r;
        u1aVar.getClass();
        int t = u1aVar.t(oq4Var, nc3Var, i);
        if (t == -4) {
            if (nc3Var.isEndOfStream()) {
                if (!z) {
                    this.y = Long.MIN_VALUE;
                }
                if (this.E) {
                    return -4;
                }
                return -3;
            }
            long j = nc3Var.e + this.w;
            nc3Var.e = j;
            if (!z) {
                this.y = Math.max(this.y, j);
                return t;
            }
        } else if (t == -5) {
            fs4 fs4Var = (fs4) oq4Var.c;
            fs4Var.getClass();
            long j2 = fs4Var.y;
            if (j2 != Long.MAX_VALUE) {
                es4 a = fs4Var.a();
                a.x = j2 + this.w;
                oq4Var.c = new fs4(a);
            }
        }
        return t;
    }

    public abstract void B(long j, long j2);

    public final void C(fs4[] fs4VarArr, u1a u1aVar, long j, long j2, w57 w57Var) {
        a7f.p(!this.E);
        this.r = u1aVar;
        this.H = w57Var;
        J();
        if (this.y == Long.MIN_VALUE) {
            this.y = j;
        }
        this.s = fs4VarArr;
        this.w = j2;
        y(fs4VarArr, j, j2, w57Var);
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
        u1a u1aVar = this.r;
        u1aVar.getClass();
        return u1aVar.o(j - this.w);
    }

    public int G(fs4 fs4Var) {
        if ("application/x-camera-motion".equals(fs4Var.t)) {
            return a37.a(4, 0, 0, 0);
        }
        return a37.a(0, 0, 0, 0);
    }

    public int H() {
        return 0;
    }

    public boolean I(long j) {
        return false;
    }

    public final void J() {
        w57 w57Var;
        if (!this.G.p() && (w57Var = this.H) != null) {
            int b = this.G.b(w57Var.a);
            if (b == -1) {
                this.I = -9223372036854775807L;
                return;
            }
            this.I = this.G.f(b, new x1c(), false).d;
            int i = w57Var.b;
            if (i != -1) {
                this.I = ha.c.a(i).e[w57Var.c];
                return;
            }
            int i2 = w57Var.e;
            if (i2 != -1) {
                ha.c.a(i2).getClass();
                this.I = 0L;
                return;
            }
            return;
        }
        this.I = -9223372036854775807L;
    }

    public final defpackage.a94 h(java.lang.Throwable r11, defpackage.fs4 r12, boolean r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ei0.h(java.lang.Throwable, fs4, boolean, int):a94");
    }

    public long j(long j, long j2) {
        if (this.n == 1) {
            if (o() || n()) {
                return 1000000L;
            }
            return 10000L;
        }
        return 10000L;
    }

    public xs6 k() {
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
        u1a u1aVar = this.r;
        u1aVar.getClass();
        return u1aVar.j();
    }

    public abstract void q();

    public abstract void s(long j, boolean z, boolean z2);

    public final void u() {
        hg3 hg3Var;
        synchronized (this.a) {
            hg3Var = this.J;
        }
        if (hg3Var != null) {
            hg3Var.g.getClass();
        }
    }

    public void i() {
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

    public void y(fs4[] fs4VarArr, long j, long j2, w57 w57Var) {
    }
}
