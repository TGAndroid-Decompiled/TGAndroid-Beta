package defpackage;

import androidx.media3.decoder.ffmpeg.FfmpegLibrary;
public abstract class nj0 implements hx8 {
    public boolean H;
    public boolean I;
    public xc7 K;
    public bj3 M;
    public final byte b;
    public as9 d;
    public int e;
    public ex8 f;
    public y0c h;
    public byte n;
    public uaa r;
    public cx4[] s;
    public long w;
    public long x;
    public final Object a = new Object();
    public final ti4 c = new ti4((byte) 5, false);
    public long y = Long.MIN_VALUE;
    public awd J = awd.a;
    public long L = -9223372036854775807L;

    public nj0(int i) {
        this.b = i;
    }

    public final int A(ti4 ti4Var, te3 te3Var, int i) {
        boolean z;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        uaa uaaVar = this.r;
        uaaVar.getClass();
        int u = uaaVar.u(ti4Var, te3Var, i);
        if (u == -4) {
            if (te3Var.isEndOfStream()) {
                if (!z) {
                    this.y = Long.MIN_VALUE;
                }
                if (this.H) {
                    return -4;
                }
                return -3;
            }
            long j = te3Var.e + this.w;
            te3Var.e = j;
            if (!z) {
                this.y = Math.max(this.y, j);
                return u;
            }
        } else if (u == -5) {
            cx4 cx4Var = (cx4) ti4Var.c;
            cx4Var.getClass();
            long j2 = cx4Var.y;
            if (j2 != Long.MAX_VALUE) {
                bx4 a = cx4Var.a();
                a.x = j2 + this.w;
                ti4Var.c = new cx4(a);
            }
        }
        return u;
    }

    public abstract void B(long j, long j2);

    public final void C(cx4[] cx4VarArr, uaa uaaVar, long j, long j2, xc7 xc7Var) {
        i4h.q(!this.H);
        this.r = uaaVar;
        this.K = xc7Var;
        J();
        if (this.y == Long.MIN_VALUE) {
            this.y = j;
        }
        this.s = cx4VarArr;
        this.w = j2;
        y(cx4VarArr, j, j2, xc7Var);
    }

    public final void D(long j, boolean z, boolean z2) {
        this.H = false;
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
        uaa uaaVar = this.r;
        uaaVar.getClass();
        return uaaVar.n(j - this.w);
    }

    public int G(cx4 cx4Var) {
        String str = cx4Var.t;
        String str2 = FfmpegLibrary.a;
        if (!vt7.m(str)) {
            return de9.b(0, 0, 0, 0);
        }
        if (!FfmpegLibrary.d(str)) {
            return de9.b(1, 0, 0, 0);
        }
        if (cx4Var.X != 0) {
            return de9.b(2, 0, 0, 0);
        }
        return 140;
    }

    public int H() {
        return 0;
    }

    public boolean I(long j) {
        return false;
    }

    public final void J() {
        xc7 xc7Var;
        if (!this.J.p() && (xc7Var = this.K) != null) {
            int b = this.J.b(xc7Var.a);
            if (b == -1) {
                this.L = -9223372036854775807L;
                return;
            }
            this.L = this.J.f(b, new xvd(), false).d;
            int i = xc7Var.b;
            if (i != -1) {
                this.L = ha.c.a(i).e[xc7Var.c];
                return;
            }
            int i2 = xc7Var.e;
            if (i2 != -1) {
                ha.c.a(i2).getClass();
                this.L = 0L;
                return;
            }
            return;
        }
        this.L = -9223372036854775807L;
    }

    public final defpackage.cd4 e(java.lang.Throwable r11, defpackage.cx4 r12, boolean r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nj0.e(java.lang.Throwable, cx4, boolean, int):cd4");
    }

    public long g(long j, long j2) {
        if (this.n == 1) {
            if (m() || l()) {
                return 1000000L;
            }
            return 10000L;
        }
        return 10000L;
    }

    public a07 h() {
        return null;
    }

    public String i() {
        return "FfmpegAudioRenderer";
    }

    public final boolean j() {
        if (this.y == Long.MIN_VALUE) {
            return true;
        }
        return false;
    }

    public boolean l() {
        return j();
    }

    public boolean m() {
        return true;
    }

    public final boolean n() {
        if (j()) {
            return this.H;
        }
        uaa uaaVar = this.r;
        uaaVar.getClass();
        return uaaVar.j();
    }

    public final void u() {
        bj3 bj3Var;
        synchronized (this.a) {
            bj3Var = this.M;
        }
        if (bj3Var != null) {
            bj3Var.g.getClass();
        }
    }

    public void f() {
    }

    public void p() {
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

    public void s(long j, boolean z, boolean z2) {
    }

    public void y(cx4[] cx4VarArr, long j, long j2, xc7 xc7Var) {
    }
}
