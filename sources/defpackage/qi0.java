package defpackage;

import androidx.media3.decoder.ffmpeg.FfmpegLibrary;
public abstract class qi0 implements zv8 {
    public boolean H;
    public boolean I;
    public sb7 K;
    public fi3 M;
    public final byte b;
    public oq9 d;
    public int e;
    public wv8 f;
    public dzb h;
    public byte n;
    public o9a r;
    public ew4[] s;
    public long w;
    public long x;
    public final Object a = new Object();
    public final bb4 c = new bb4((byte) 6, false);
    public long y = Long.MIN_VALUE;
    public uac J = uac.a;
    public long L = -9223372036854775807L;

    public qi0(int i) {
        this.b = i;
    }

    public final int A(bb4 bb4Var, xd3 xd3Var, int i) {
        boolean z;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        o9a o9aVar = this.r;
        o9aVar.getClass();
        int b = o9aVar.b(bb4Var, xd3Var, i);
        if (b == -4) {
            if (xd3Var.isEndOfStream()) {
                if (!z) {
                    this.y = Long.MIN_VALUE;
                }
                if (this.H) {
                    return -4;
                }
                return -3;
            }
            long j = xd3Var.e + this.w;
            xd3Var.e = j;
            if (!z) {
                this.y = Math.max(this.y, j);
                return b;
            }
        } else if (b == -5) {
            ew4 ew4Var = (ew4) bb4Var.c;
            ew4Var.getClass();
            long j2 = ew4Var.y;
            if (j2 != Long.MAX_VALUE) {
                dw4 a = ew4Var.a();
                a.x = j2 + this.w;
                bb4Var.c = new ew4(a);
            }
        }
        return b;
    }

    public abstract void B(long j, long j2);

    public final void C(ew4[] ew4VarArr, o9a o9aVar, long j, long j2, sb7 sb7Var) {
        nif.q(!this.H);
        this.r = o9aVar;
        this.K = sb7Var;
        J();
        if (this.y == Long.MIN_VALUE) {
            this.y = j;
        }
        this.s = ew4VarArr;
        this.w = j2;
        y(ew4VarArr, j, j2, sb7Var);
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
        o9a o9aVar = this.r;
        o9aVar.getClass();
        return o9aVar.p(j - this.w);
    }

    public int G(ew4 ew4Var) {
        String str = ew4Var.t;
        String str2 = FfmpegLibrary.a;
        if (!ns7.m(str)) {
            return le9.c(0, 0, 0, 0);
        }
        if (!FfmpegLibrary.d(str)) {
            return le9.c(1, 0, 0, 0);
        }
        if (ew4Var.X != 0) {
            return le9.c(2, 0, 0, 0);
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
        sb7 sb7Var;
        if (!this.J.p() && (sb7Var = this.K) != null) {
            int b = this.J.b(sb7Var.a);
            if (b == -1) {
                this.L = -9223372036854775807L;
                return;
            }
            this.L = this.J.f(b, new rac(), false).d;
            int i = sb7Var.b;
            if (i != -1) {
                this.L = ha.c.a(i).e[sb7Var.c];
                return;
            }
            int i2 = sb7Var.e;
            if (i2 != -1) {
                ha.c.a(i2).getClass();
                this.L = 0L;
                return;
            }
            return;
        }
        this.L = -9223372036854775807L;
    }

    public final defpackage.dc4 e(java.lang.Throwable r11, defpackage.ew4 r12, boolean r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qi0.e(java.lang.Throwable, ew4, boolean, int):dc4");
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

    public xy6 h() {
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
        o9a o9aVar = this.r;
        o9aVar.getClass();
        return o9aVar.k();
    }

    public final void u() {
        fi3 fi3Var;
        synchronized (this.a) {
            fi3Var = this.M;
        }
        if (fi3Var != null) {
            fi3Var.g.getClass();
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

    public void s(long j, boolean z, boolean z2) {
    }

    public void y(ew4[] ew4VarArr, long j, long j2, sb7 sb7Var) {
    }
}
