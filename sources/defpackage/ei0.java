package defpackage;
public abstract class ei0 implements gp8 {
    public boolean E;
    public boolean F;
    public a67 H;
    public hg3 J;
    public final byte b;
    public qj9 d;
    public int e;
    public dp8 f;
    public arb h;
    public byte n;
    public y1a r;
    public is4[] s;
    public long w;
    public long x;
    public final Object a = new Object();
    public final rq4 c = new rq4((byte) 2);
    public long y = Long.MIN_VALUE;
    public j2c G = j2c.a;
    public long I = -9223372036854775807L;

    public ei0(int i) {
        this.b = i;
    }

    public final int A(rq4 rq4Var, nc3 nc3Var, int i) {
        boolean z;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        y1a y1aVar = this.r;
        y1aVar.getClass();
        int t = y1aVar.t(rq4Var, nc3Var, i);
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
            is4 is4Var = (is4) rq4Var.c;
            is4Var.getClass();
            long j2 = is4Var.y;
            if (j2 != Long.MAX_VALUE) {
                hs4 a = is4Var.a();
                a.x = j2 + this.w;
                rq4Var.c = new is4(a);
            }
        }
        return t;
    }

    public abstract void B(long j, long j2);

    public final void C(is4[] is4VarArr, y1a y1aVar, long j, long j2, a67 a67Var) {
        m7f.p(!this.E);
        this.r = y1aVar;
        this.H = a67Var;
        J();
        if (this.y == Long.MIN_VALUE) {
            this.y = j;
        }
        this.s = is4VarArr;
        this.w = j2;
        y(is4VarArr, j, j2, a67Var);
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
        y1a y1aVar = this.r;
        y1aVar.getClass();
        return y1aVar.o(j - this.w);
    }

    public int G(is4 is4Var) {
        if ("application/x-camera-motion".equals(is4Var.t)) {
            return e37.a(4, 0, 0, 0);
        }
        return e37.a(0, 0, 0, 0);
    }

    public int H() {
        return 0;
    }

    public boolean I(long j) {
        return false;
    }

    public final void J() {
        a67 a67Var;
        if (!this.G.p() && (a67Var = this.H) != null) {
            int b = this.G.b(a67Var.a);
            if (b == -1) {
                this.I = -9223372036854775807L;
                return;
            }
            this.I = this.G.f(b, new g2c(), false).d;
            int i = a67Var.b;
            if (i != -1) {
                this.I = ha.c.a(i).e[a67Var.c];
                return;
            }
            int i2 = a67Var.e;
            if (i2 != -1) {
                ha.c.a(i2).getClass();
                this.I = 0L;
                return;
            }
            return;
        }
        this.I = -9223372036854775807L;
    }

    public final defpackage.d94 h(java.lang.Throwable r11, defpackage.is4 r12, boolean r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ei0.h(java.lang.Throwable, is4, boolean, int):d94");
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

    public at6 k() {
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
        y1a y1aVar = this.r;
        y1aVar.getClass();
        return y1aVar.j();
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

    public void y(is4[] is4VarArr, long j, long j2, a67 a67Var) {
    }
}
