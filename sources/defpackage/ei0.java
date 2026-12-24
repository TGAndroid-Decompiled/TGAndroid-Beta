package defpackage;
public abstract class ei0 implements yq8 {
    public boolean E;
    public boolean F;
    public f77 H;
    public eg3 J;
    public final byte b;
    public nl9 d;
    public int e;
    public vq8 f;
    public itb h;
    public byte n;
    public t3a r;
    public is4[] s;
    public long w;
    public long x;
    public final Object a = new Object();
    public final fn4 c = new fn4((byte) 3, false);
    public long y = Long.MIN_VALUE;
    public y4c G = y4c.a;
    public long I = -9223372036854775807L;

    public ei0(int i) {
        this.b = i;
    }

    public final int A(fn4 fn4Var, ic3 ic3Var, int i) {
        boolean z;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        t3a t3aVar = this.r;
        t3aVar.getClass();
        int r = t3aVar.r(fn4Var, ic3Var, i);
        if (r == -4) {
            if (ic3Var.isEndOfStream()) {
                if (!z) {
                    this.y = Long.MIN_VALUE;
                }
                if (this.E) {
                    return -4;
                }
                return -3;
            }
            long j = ic3Var.e + this.w;
            ic3Var.e = j;
            if (!z) {
                this.y = Math.max(this.y, j);
                return r;
            }
        } else if (r == -5) {
            is4 is4Var = (is4) fn4Var.c;
            is4Var.getClass();
            long j2 = is4Var.y;
            if (j2 != Long.MAX_VALUE) {
                hs4 a = is4Var.a();
                a.x = j2 + this.w;
                fn4Var.c = new is4(a);
            }
        }
        return r;
    }

    public abstract void B(long j, long j2);

    public final void C(is4[] is4VarArr, t3a t3aVar, long j, long j2, f77 f77Var) {
        uaf.p(!this.E);
        this.r = t3aVar;
        this.H = f77Var;
        J();
        if (this.y == Long.MIN_VALUE) {
            this.y = j;
        }
        this.s = is4VarArr;
        this.w = j2;
        y(is4VarArr, j, j2, f77Var);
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
        t3a t3aVar = this.r;
        t3aVar.getClass();
        return t3aVar.o(j - this.w);
    }

    public int G(is4 is4Var) {
        if ("application/x-camera-motion".equals(is4Var.t)) {
            return j47.a(4, 0, 0, 0);
        }
        return j47.a(0, 0, 0, 0);
    }

    public int H() {
        return 0;
    }

    public boolean I(long j) {
        return false;
    }

    public final void J() {
        f77 f77Var;
        if (!this.G.p() && (f77Var = this.H) != null) {
            int b = this.G.b(f77Var.a);
            if (b == -1) {
                this.I = -9223372036854775807L;
                return;
            }
            this.I = this.G.f(b, new v4c(), false).d;
            int i = f77Var.b;
            if (i != -1) {
                this.I = ha.c.a(i).e[f77Var.c];
                return;
            }
            int i2 = f77Var.e;
            if (i2 != -1) {
                ha.c.a(i2).getClass();
                this.I = 0L;
                return;
            }
            return;
        }
        this.I = -9223372036854775807L;
    }

    public final defpackage.a94 e(java.lang.Throwable r11, defpackage.is4 r12, boolean r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ei0.e(java.lang.Throwable, is4, boolean, int):a94");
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

    public eu6 k() {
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
        t3a t3aVar = this.r;
        t3aVar.getClass();
        return t3aVar.j();
    }

    public abstract void q();

    public abstract void s(long j, boolean z, boolean z2);

    public final void u() {
        eg3 eg3Var;
        synchronized (this.a) {
            eg3Var = this.J;
        }
        if (eg3Var != null) {
            eg3Var.g.getClass();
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

    public void y(is4[] is4VarArr, long j, long j2, f77 f77Var) {
    }
}
