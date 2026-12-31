package defpackage;

import android.graphics.Bitmap;
import android.os.Trace;
import java.util.ArrayDeque;
public final class cr5 extends oi0 {
    public final ml0 N;
    public final ia3 O;
    public final ArrayDeque P;
    public boolean Q;
    public boolean R;
    public br5 S;
    public long T;
    public long U;
    public byte V;
    public int W;
    public qq4 X;
    public nl0 Y;
    public ia3 Z;
    public h84 a0;
    public Bitmap b0;
    public boolean c0;
    public te1 d0;
    public te1 e0;
    public int f0;
    public boolean g0;

    public cr5(ml0 ml0Var) {
        super(4);
        this.N = ml0Var;
        this.O = new ia3(0, 0);
        this.S = br5.c;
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
                oj3 oj3Var = this.c;
                oj3Var.j();
                ia3 ia3Var = this.O;
                ia3Var.clear();
                int A = A(oj3Var, ia3Var, 2);
                if (A == -5) {
                    qq4 qq4Var = (qq4) oj3Var.c;
                    qq4Var.getClass();
                    this.X = qq4Var;
                    this.g0 = true;
                } else if (A == -4) {
                    a7i.q(ia3Var.isEndOfStream());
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
            } catch (qp5 e) {
                throw e(e, null, false, 4003);
            }
        }
    }

    @Override
    public final int G(qq4 qq4Var) {
        return ml0.c(qq4Var);
    }

    public final boolean K(long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cr5.K(long):boolean");
    }

    public final boolean L(long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cr5.L(long):boolean");
    }

    public final void M() {
        if (!this.g0) {
            return;
        }
        qq4 qq4Var = this.X;
        qq4Var.getClass();
        int c = ml0.c(qq4Var);
        if (c != dd8.b(4, 0, 0, 0) && c != dd8.b(3, 0, 0, 0)) {
            throw e(new Exception("Provided decoder factory can't create decoder for format."), this.X, false, 4005);
        }
        nl0 nl0Var = this.Y;
        if (nl0Var != null) {
            nl0Var.release();
        }
        this.Y = new nl0(this.N.a);
        this.g0 = false;
    }

    public final void N() {
        this.Z = null;
        this.V = (byte) 0;
        this.U = -9223372036854775807L;
        nl0 nl0Var = this.Y;
        if (nl0Var != null) {
            nl0Var.release();
            this.Y = null;
        }
    }

    @Override
    public final void d(int i, Object obj) {
        if (i == 15 || i != 23) {
            return;
        }
        this.a0 = (h84) obj;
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
    public final void o() {
        this.X = null;
        this.S = br5.c;
        this.P.clear();
        N();
    }

    @Override
    public final void p(boolean z, boolean z2) {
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
        nl0 nl0Var = this.Y;
        if (nl0Var != null) {
            nl0Var.flush();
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
    public final void y(defpackage.qq4[] r5, long r6, long r8, defpackage.k37 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cr5.y(qq4[], long, long, k37):void");
    }
}
