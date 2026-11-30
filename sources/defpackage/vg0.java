package defpackage;
public abstract class vg0 implements ni8 {
    public boolean E;
    public boolean F;
    public z07 H;
    public ud3 J;
    public final byte b;
    public yc9 d;
    public int e;
    public ki8 f;
    public ljb h;
    public byte n;
    public jv9 r;
    public ip4[] s;
    public long w;
    public long x;
    public final Object a = new Object();
    public final vn4 c = new vn4((byte) 1, false);
    public long y = Long.MIN_VALUE;
    public qub G = qub.a;
    public long I = -9223372036854775807L;

    public vg0(int i) {
        this.b = i;
    }

    public final int A(vn4 vn4Var, ba3 ba3Var, int i) {
        boolean z;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        jv9 jv9Var = this.r;
        jv9Var.getClass();
        int i2 = jv9Var.i(vn4Var, ba3Var, i);
        if (i2 == -4) {
            if (ba3Var.isEndOfStream()) {
                if (!z) {
                    this.y = Long.MIN_VALUE;
                }
                if (this.E) {
                    return -4;
                }
                return -3;
            }
            long j = ba3Var.e + this.w;
            ba3Var.e = j;
            if (!z) {
                this.y = Math.max(this.y, j);
                return i2;
            }
        } else if (i2 == -5) {
            ip4 ip4Var = (ip4) vn4Var.c;
            ip4Var.getClass();
            long j2 = ip4Var.y;
            if (j2 != Long.MAX_VALUE) {
                hp4 a = ip4Var.a();
                a.x = j2 + this.w;
                vn4Var.c = new ip4(a);
            }
        }
        return i2;
    }

    public abstract void B(long j, long j2);

    public final void C(ip4[] ip4VarArr, jv9 jv9Var, long j, long j2, z07 z07Var) {
        yye.p(!this.E);
        this.r = jv9Var;
        this.H = z07Var;
        J();
        if (this.y == Long.MIN_VALUE) {
            this.y = j;
        }
        this.s = ip4VarArr;
        this.w = j2;
        y(ip4VarArr, j, j2, z07Var);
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
        jv9 jv9Var = this.r;
        jv9Var.getClass();
        return jv9Var.o(j - this.w);
    }

    public int G(ip4 ip4Var) {
        if ("application/x-camera-motion".equals(ip4Var.t)) {
            return uv6.a(4, 0, 0, 0);
        }
        return uv6.a(0, 0, 0, 0);
    }

    public int H() {
        return 0;
    }

    public boolean I(long j) {
        return false;
    }

    public final void J() {
        z07 z07Var;
        if (!this.G.p() && (z07Var = this.H) != null) {
            int b = this.G.b(z07Var.a);
            if (b == -1) {
                this.I = -9223372036854775807L;
                return;
            }
            this.I = this.G.f(b, new nub(), false).d;
            int i = z07Var.b;
            if (i != -1) {
                this.I = da.c.a(i).e[z07Var.c];
                return;
            }
            int i2 = z07Var.e;
            if (i2 != -1) {
                da.c.a(i2).getClass();
                this.I = 0L;
                return;
            }
            return;
        }
        this.I = -9223372036854775807L;
    }

    public final defpackage.n64 e(java.lang.Throwable r11, defpackage.ip4 r12, boolean r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg0.e(java.lang.Throwable, ip4, boolean, int):n64");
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

    public mn6 k() {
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
        jv9 jv9Var = this.r;
        jv9Var.getClass();
        return jv9Var.k();
    }

    public abstract void q();

    public abstract void s(long j, boolean z, boolean z2);

    public final void u() {
        ud3 ud3Var;
        synchronized (this.a) {
            ud3Var = this.J;
        }
        if (ud3Var != null) {
            ud3Var.g.getClass();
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

    public void y(ip4[] ip4VarArr, long j, long j2, z07 z07Var) {
    }
}
