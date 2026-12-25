package defpackage;

import androidx.media3.decoder.ffmpeg.FfmpegLibrary;
public abstract class qj0 implements mw8 {
    public boolean H;
    public boolean I;
    public qc7 K;
    public ij3 M;
    public final byte b;
    public gr9 d;
    public int e;
    public jw8 f;
    public yzb h;
    public byte n;
    public caa r;
    public gx4[] s;
    public long w;
    public long x;
    public final Object a = new Object();
    public final yi4 c = new yi4((byte) 5, false);
    public long y = Long.MIN_VALUE;
    public lbc J = lbc.a;
    public long L = -9223372036854775807L;

    public qj0(int i) {
        this.b = i;
    }

    public final int A(yi4 yi4Var, ze3 ze3Var, int i) {
        boolean z;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        caa caaVar = this.r;
        caaVar.getClass();
        int r = caaVar.r(yi4Var, ze3Var, i);
        if (r == -4) {
            if (ze3Var.isEndOfStream()) {
                if (!z) {
                    this.y = Long.MIN_VALUE;
                }
                if (this.H) {
                    return -4;
                }
                return -3;
            }
            long j = ze3Var.e + this.w;
            ze3Var.e = j;
            if (!z) {
                this.y = Math.max(this.y, j);
                return r;
            }
        } else if (r == -5) {
            gx4 gx4Var = (gx4) yi4Var.c;
            gx4Var.getClass();
            long j2 = gx4Var.y;
            if (j2 != Long.MAX_VALUE) {
                fx4 a = gx4Var.a();
                a.x = j2 + this.w;
                yi4Var.c = new gx4(a);
            }
        }
        return r;
    }

    public abstract void B(long j, long j2);

    public final void C(gx4[] gx4VarArr, caa caaVar, long j, long j2, qc7 qc7Var) {
        tjf.q(!this.H);
        this.r = caaVar;
        this.K = qc7Var;
        J();
        if (this.y == Long.MIN_VALUE) {
            this.y = j;
        }
        this.s = gx4VarArr;
        this.w = j2;
        y(gx4VarArr, j, j2, qc7Var);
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
        r(j, z, z2);
    }

    public final int F(long j) {
        caa caaVar = this.r;
        caaVar.getClass();
        return caaVar.o(j - this.w);
    }

    public int G(gx4 gx4Var) {
        String str = gx4Var.t;
        String str2 = FfmpegLibrary.a;
        if (!lt7.m(str)) {
            return hd9.b(0, 0, 0, 0);
        }
        if (!FfmpegLibrary.d(str)) {
            return hd9.b(1, 0, 0, 0);
        }
        if (gx4Var.X != 0) {
            return hd9.b(2, 0, 0, 0);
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
        qc7 qc7Var;
        if (!this.J.p() && (qc7Var = this.K) != null) {
            int b = this.J.b(qc7Var.a);
            if (b == -1) {
                this.L = -9223372036854775807L;
                return;
            }
            this.L = this.J.f(b, new ibc(), false).d;
            int i = qc7Var.b;
            if (i != -1) {
                this.L = ha.c.a(i).e[qc7Var.c];
                return;
            }
            int i2 = qc7Var.e;
            if (i2 != -1) {
                ha.c.a(i2).getClass();
                this.L = 0L;
                return;
            }
            return;
        }
        this.L = -9223372036854775807L;
    }

    public final defpackage.hd4 e(java.lang.Throwable r11, defpackage.gx4 r12, boolean r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qj0.e(java.lang.Throwable, gx4, boolean, int):hd4");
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

    public tz6 h() {
        return null;
    }

    public String i() {
        return "FfmpegAudioRenderer";
    }

    public final boolean k() {
        if (this.y == Long.MIN_VALUE) {
            return true;
        }
        return false;
    }

    public boolean l() {
        return k();
    }

    public boolean m() {
        return true;
    }

    public final boolean n() {
        if (k()) {
            return this.H;
        }
        caa caaVar = this.r;
        caaVar.getClass();
        return caaVar.j();
    }

    public final void u() {
        ij3 ij3Var;
        synchronized (this.a) {
            ij3Var = this.M;
        }
        if (ij3Var != null) {
            ij3Var.g.getClass();
        }
    }

    public void f() {
    }

    public void o() {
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

    public void q(boolean z, boolean z2) {
    }

    public void r(long j, boolean z, boolean z2) {
    }

    public void y(gx4[] gx4VarArr, long j, long j2, qc7 qc7Var) {
    }
}
