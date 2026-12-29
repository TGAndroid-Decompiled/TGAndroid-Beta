package defpackage;

import androidx.media3.decoder.ffmpeg.FfmpegLibrary;
public abstract class ui0 implements pq8 {
    public boolean H;
    public boolean I;
    public h77 K;
    public hg3 M;
    public final byte b;
    public nk9 d;
    public int e;
    public mq8 f;
    public irb h;
    public byte n;
    public y2a r;
    public et4[] s;
    public long w;
    public long x;
    public final Object a = new Object();
    public final ey3 c = new ey3((byte) 9, false);
    public long y = Long.MIN_VALUE;
    public dqe J = dqe.a;
    public long L = -9223372036854775807L;

    public ui0(int i) {
        this.b = i;
    }

    public final int A(ey3 ey3Var, xb3 xb3Var, int i) {
        boolean z;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        y2a y2aVar = this.r;
        y2aVar.getClass();
        int p = y2aVar.p(ey3Var, xb3Var, i);
        if (p == -4) {
            if (xb3Var.isEndOfStream()) {
                if (!z) {
                    this.y = Long.MIN_VALUE;
                }
                if (this.H) {
                    return -4;
                }
                return -3;
            }
            long j = xb3Var.e + this.w;
            xb3Var.e = j;
            if (!z) {
                this.y = Math.max(this.y, j);
                return p;
            }
        } else if (p == -5) {
            et4 et4Var = (et4) ey3Var.c;
            et4Var.getClass();
            long j2 = et4Var.y;
            if (j2 != Long.MAX_VALUE) {
                dt4 a = et4Var.a();
                a.x = j2 + this.w;
                ey3Var.c = new et4(a);
            }
        }
        return p;
    }

    public abstract void B(long j, long j2);

    public final void C(et4[] et4VarArr, y2a y2aVar, long j, long j2, h77 h77Var) {
        wyh.q(!this.H);
        this.r = y2aVar;
        this.K = h77Var;
        J();
        if (this.y == Long.MIN_VALUE) {
            this.y = j;
        }
        this.s = et4VarArr;
        this.w = j2;
        y(et4VarArr, j, j2, h77Var);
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
        y2a y2aVar = this.r;
        y2aVar.getClass();
        return y2aVar.o(j - this.w);
    }

    public int G(et4 et4Var) {
        String str = et4Var.t;
        String str2 = FfmpegLibrary.a;
        if (!xn7.m(str)) {
            return y69.b(0, 0, 0, 0);
        }
        if (!FfmpegLibrary.d(str)) {
            return y69.b(1, 0, 0, 0);
        }
        if (et4Var.X != 0) {
            return y69.b(2, 0, 0, 0);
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
        h77 h77Var;
        if (!this.J.p() && (h77Var = this.K) != null) {
            int b = this.J.b(h77Var.a);
            if (b == -1) {
                this.L = -9223372036854775807L;
                return;
            }
            this.L = this.J.f(b, new aqe(), false).d;
            int i = h77Var.b;
            if (i != -1) {
                this.L = fa.c.a(i).e[h77Var.c];
                return;
            }
            int i2 = h77Var.e;
            if (i2 != -1) {
                fa.c.a(i2).getClass();
                this.L = 0L;
                return;
            }
            return;
        }
        this.L = -9223372036854775807L;
    }

    public final defpackage.o94 e(java.lang.Throwable r11, defpackage.et4 r12, boolean r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ui0.e(java.lang.Throwable, et4, boolean, int):o94");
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

    public ju6 h() {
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
        y2a y2aVar = this.r;
        y2aVar.getClass();
        return y2aVar.d();
    }

    public final void u() {
        hg3 hg3Var;
        synchronized (this.a) {
            hg3Var = this.M;
        }
        if (hg3Var != null) {
            hg3Var.g.getClass();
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

    public void q(boolean z, boolean z2) {
    }

    public void r(long j, boolean z, boolean z2) {
    }

    public void y(et4[] et4VarArr, long j, long j2, h77 h77Var) {
    }
}
