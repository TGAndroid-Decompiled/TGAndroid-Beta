package defpackage;

import android.graphics.Bitmap;
import android.os.Trace;
import java.util.ArrayDeque;
public final class ku5 extends ui0 {
    public final sl0 N;
    public final xb3 O;
    public final ArrayDeque P;
    public boolean Q;
    public boolean R;
    public ju5 S;
    public long T;
    public long U;
    public byte V;
    public int W;
    public et4 X;
    public tl0 Y;
    public xb3 Z;
    public ia4 a0;
    public Bitmap b0;
    public boolean c0;
    public if1 d0;
    public if1 e0;
    public int f0;
    public boolean g0;

    public ku5(sl0 sl0Var) {
        super(4);
        this.N = sl0Var;
        this.O = new xb3(0, 0);
        this.S = ju5.c;
        this.P = new ArrayDeque();
        this.U = -9223372036854775807L;
        this.T = -9223372036854775807L;
        this.V = (byte) 0;
        this.W = 1;
    }

    @Override
    public final void B(long j, long j2) {
        if (!this.R) {
            if (this.X == null) {
                ey3 ey3Var = this.c;
                ey3Var.b();
                xb3 xb3Var = this.O;
                xb3Var.clear();
                int A = A(ey3Var, xb3Var, 2);
                if (A == -5) {
                    et4 et4Var = (et4) ey3Var.c;
                    et4Var.getClass();
                    this.X = et4Var;
                    this.g0 = true;
                } else if (A == -4) {
                    wyh.q(xb3Var.isEndOfStream());
                    this.Q = true;
                    this.R = true;
                    return;
                } else {
                    return;
                }
            }
            if (this.Y == null) {
                M();
            }
            try {
                Trace.beginSection("drainAndFeedDecoder");
                do {
                } while (K(j));
                do {
                } while (L(j));
                Trace.endSection();
            } catch (xs5 e) {
                throw e(e, null, false, 4003);
            }
        }
    }

    @Override
    public final int G(et4 et4Var) {
        return sl0.d(et4Var);
    }

    public final boolean K(long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ku5.K(long):boolean");
    }

    public final boolean L(long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ku5.L(long):boolean");
    }

    public final void M() {
        if (!this.g0) {
            return;
        }
        et4 et4Var = this.X;
        et4Var.getClass();
        int d = sl0.d(et4Var);
        if (d != y69.b(4, 0, 0, 0) && d != y69.b(3, 0, 0, 0)) {
            throw e(new Exception("Provided decoder factory can't create decoder for format."), this.X, false, 4005);
        }
        tl0 tl0Var = this.Y;
        if (tl0Var != null) {
            tl0Var.release();
        }
        this.Y = new tl0(this.N.a);
        this.g0 = false;
    }

    public final void N() {
        this.Z = null;
        this.V = (byte) 0;
        this.U = -9223372036854775807L;
        tl0 tl0Var = this.Y;
        if (tl0Var != null) {
            tl0Var.release();
            this.Y = null;
        }
    }

    @Override
    public final void d(int i, Object obj) {
        if (i == 15 || i != 23) {
            return;
        }
        this.a0 = (ia4) obj;
    }

    @Override
    public final String i() {
        return "ImageRenderer";
    }

    @Override
    public final boolean l() {
        return this.R;
    }

    @Override
    public final boolean m() {
        int i = this.W;
        if (i != 3) {
            if (i != 0 || !this.c0) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final void p() {
        this.X = null;
        this.S = ju5.c;
        this.P.clear();
        N();
    }

    @Override
    public final void q(boolean z, boolean z2) {
        this.W = z2 ? 1 : 0;
    }

    @Override
    public final void r(long j, boolean z, boolean z2) {
        this.W = Math.min(this.W, 1);
        this.R = false;
        this.Q = false;
        this.b0 = null;
        this.d0 = null;
        this.e0 = null;
        this.c0 = false;
        this.Z = null;
        tl0 tl0Var = this.Y;
        if (tl0Var != null) {
            tl0Var.flush();
        }
        this.P.clear();
    }

    @Override
    public final void t() {
        N();
    }

    @Override
    public final void v() {
        N();
        this.W = Math.min(this.W, 1);
    }

    @Override
    public final void y(defpackage.et4[] r5, long r6, long r8, defpackage.h77 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ku5.y(et4[], long, long, h77):void");
    }
}
