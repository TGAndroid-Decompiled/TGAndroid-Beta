package defpackage;

import androidx.media3.decoder.ffmpeg.FfmpegLibrary;
public abstract class oi0 implements vl8 {
    public boolean H;
    public boolean I;
    public k37 K;
    public qe3 M;
    public final byte b;
    public df9 d;
    public int e;
    public sl8 f;
    public xjb h;
    public byte n;
    public ax9 r;
    public qq4[] s;
    public long w;
    public long x;
    public final Object a = new Object();
    public final oj3 c = new oj3((byte) 11, false);
    public long y = Long.MIN_VALUE;
    public zye J = zye.a;
    public long L = -9223372036854775807L;

    public oi0(int i) {
        this.b = i;
    }

    public final int A(oj3 oj3Var, ia3 ia3Var, int i) {
        boolean z;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        ax9 ax9Var = this.r;
        ax9Var.getClass();
        int p = ax9Var.p(oj3Var, ia3Var, i);
        if (p == -4) {
            if (ia3Var.isEndOfStream()) {
                if (!z) {
                    this.y = Long.MIN_VALUE;
                }
                if (this.H) {
                    return -4;
                }
                return -3;
            }
            long j = ia3Var.e + this.w;
            ia3Var.e = j;
            if (!z) {
                this.y = Math.max(this.y, j);
                return p;
            }
        } else if (p == -5) {
            qq4 qq4Var = (qq4) oj3Var.c;
            qq4Var.getClass();
            long j2 = qq4Var.y;
            if (j2 != Long.MAX_VALUE) {
                pq4 a = qq4Var.a();
                a.x = j2 + this.w;
                oj3Var.c = new qq4(a);
            }
        }
        return p;
    }

    public abstract void B(long j, long j2);

    public final void C(qq4[] qq4VarArr, ax9 ax9Var, long j, long j2, k37 k37Var) {
        a7i.q(!this.H);
        this.r = ax9Var;
        this.K = k37Var;
        J();
        if (this.y == Long.MIN_VALUE) {
            this.y = j;
        }
        this.s = qq4VarArr;
        this.w = j2;
        y(qq4VarArr, j, j2, k37Var);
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
        ax9 ax9Var = this.r;
        ax9Var.getClass();
        return ax9Var.n(j - this.w);
    }

    public int G(qq4 qq4Var) {
        String str = qq4Var.t;
        String str2 = FfmpegLibrary.a;
        if (!rj7.m(str)) {
            return dd8.b(0, 0, 0, 0);
        }
        if (!FfmpegLibrary.d(str)) {
            return dd8.b(1, 0, 0, 0);
        }
        if (qq4Var.X != 0) {
            return dd8.b(2, 0, 0, 0);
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
        k37 k37Var;
        if (!this.J.p() && (k37Var = this.K) != null) {
            int b = this.J.b(k37Var.a);
            if (b == -1) {
                this.L = -9223372036854775807L;
                return;
            }
            this.L = this.J.f(b, new wye(), false).d;
            int i = k37Var.b;
            if (i != -1) {
                this.L = ha.c.a(i).e[k37Var.c];
                return;
            }
            int i2 = k37Var.e;
            if (i2 != -1) {
                ha.c.a(i2).getClass();
                this.L = 0L;
                return;
            }
            return;
        }
        this.L = -9223372036854775807L;
    }

    public final defpackage.n74 e(java.lang.Throwable r11, defpackage.qq4 r12, boolean r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oi0.e(java.lang.Throwable, qq4, boolean, int):n74");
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

    public mq6 h() {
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
        ax9 ax9Var = this.r;
        ax9Var.getClass();
        return ax9Var.j();
    }

    public final void u() {
        qe3 qe3Var;
        synchronized (this.a) {
            qe3Var = this.M;
        }
        if (qe3Var != null) {
            qe3Var.g.getClass();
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

    public void p(boolean z, boolean z2) {
    }

    public void r(long j, boolean z, boolean z2) {
    }

    public void y(qq4[] qq4VarArr, long j, long j2, k37 k37Var) {
    }
}
