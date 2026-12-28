package defpackage;

import androidx.media3.decoder.ffmpeg.FfmpegLibrary;
public abstract class ui0 implements xo8 {
    public boolean H;
    public boolean I;
    public a67 K;
    public gg3 M;
    public final byte b;
    public vi9 d;
    public int e;
    public uo8 f;
    public apb h;
    public byte n;
    public f1a r;
    public dt4[] s;
    public long w;
    public long x;
    public final Object a = new Object();
    public final dy3 c = new dy3((byte) 9, false);
    public long y = Long.MIN_VALUE;
    public cne J = cne.a;
    public long L = -9223372036854775807L;

    public ui0(int i) {
        this.b = i;
    }

    public final int A(dy3 dy3Var, wb3 wb3Var, int i) {
        boolean z;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        f1a f1aVar = this.r;
        f1aVar.getClass();
        int p = f1aVar.p(dy3Var, wb3Var, i);
        if (p == -4) {
            if (wb3Var.isEndOfStream()) {
                if (!z) {
                    this.y = Long.MIN_VALUE;
                }
                if (this.H) {
                    return -4;
                }
                return -3;
            }
            long j = wb3Var.e + this.w;
            wb3Var.e = j;
            if (!z) {
                this.y = Math.max(this.y, j);
                return p;
            }
        } else if (p == -5) {
            dt4 dt4Var = (dt4) dy3Var.c;
            dt4Var.getClass();
            long j2 = dt4Var.y;
            if (j2 != Long.MAX_VALUE) {
                ct4 a = dt4Var.a();
                a.x = j2 + this.w;
                dy3Var.c = new dt4(a);
            }
        }
        return p;
    }

    public abstract void B(long j, long j2);

    public final void C(dt4[] dt4VarArr, f1a f1aVar, long j, long j2, a67 a67Var) {
        evh.q(!this.H);
        this.r = f1aVar;
        this.K = a67Var;
        J();
        if (this.y == Long.MIN_VALUE) {
            this.y = j;
        }
        this.s = dt4VarArr;
        this.w = j2;
        y(dt4VarArr, j, j2, a67Var);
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
        f1a f1aVar = this.r;
        f1aVar.getClass();
        return f1aVar.o(j - this.w);
    }

    public int G(dt4 dt4Var) {
        String str = dt4Var.t;
        String str2 = FfmpegLibrary.a;
        if (!sm7.m(str)) {
            return g59.b(0, 0, 0, 0);
        }
        if (!FfmpegLibrary.d(str)) {
            return g59.b(1, 0, 0, 0);
        }
        if (dt4Var.X != 0) {
            return g59.b(2, 0, 0, 0);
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
        a67 a67Var;
        if (!this.J.p() && (a67Var = this.K) != null) {
            int b = this.J.b(a67Var.a);
            if (b == -1) {
                this.L = -9223372036854775807L;
                return;
            }
            this.L = this.J.f(b, new zme(), false).d;
            int i = a67Var.b;
            if (i != -1) {
                this.L = fa.c.a(i).e[a67Var.c];
                return;
            }
            int i2 = a67Var.e;
            if (i2 != -1) {
                fa.c.a(i2).getClass();
                this.L = 0L;
                return;
            }
            return;
        }
        this.L = -9223372036854775807L;
    }

    public final defpackage.n94 e(java.lang.Throwable r11, defpackage.dt4 r12, boolean r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ui0.e(java.lang.Throwable, dt4, boolean, int):n94");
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

    public ct6 h() {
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
        f1a f1aVar = this.r;
        f1aVar.getClass();
        return f1aVar.d();
    }

    public final void u() {
        gg3 gg3Var;
        synchronized (this.a) {
            gg3Var = this.M;
        }
        if (gg3Var != null) {
            gg3Var.g.getClass();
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

    public void y(dt4[] dt4VarArr, long j, long j2, a67 a67Var) {
    }
}
