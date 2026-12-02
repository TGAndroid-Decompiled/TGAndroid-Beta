package defpackage;

import android.graphics.Bitmap;
import android.os.Trace;
import java.util.ArrayDeque;
public final class nr5 extends sh0 {
    public final tk0 K;
    public final rb3 L;
    public final ArrayDeque M;
    public boolean N;
    public boolean O;
    public mr5 P;
    public long Q;
    public long R;
    public byte S;
    public int T;
    public dr4 U;
    public uk0 V;
    public rb3 W;
    public w84 X;
    public Bitmap Y;
    public boolean Z;
    public se1 a0;
    public se1 b0;
    public int c0;
    public boolean d0;

    public nr5(tk0 tk0Var) {
        super(4);
        this.K = tk0Var;
        this.L = new rb3(0, 0);
        this.P = mr5.c;
        this.M = new ArrayDeque();
        this.R = -9223372036854775807L;
        this.Q = -9223372036854775807L;
        this.S = (byte) 0;
        this.T = 1;
    }

    @Override
    public final void B(long j, long j2) {
        if (!this.O) {
            if (this.U == null) {
                em4 em4Var = this.c;
                em4Var.i();
                rb3 rb3Var = this.L;
                rb3Var.clear();
                int A = A(em4Var, rb3Var, 2);
                if (A == -5) {
                    dr4 dr4Var = (dr4) em4Var.c;
                    dr4Var.getClass();
                    this.U = dr4Var;
                    this.d0 = true;
                } else if (A == -4) {
                    w2f.p(rb3Var.isEndOfStream());
                    this.N = true;
                    this.O = true;
                    return;
                } else {
                    return;
                }
            }
            if (this.V == null) {
                M();
            }
            try {
                Trace.beginSection("drainAndFeedDecoder");
                do {
                } while (K(j));
                do {
                } while (L(j));
                Trace.endSection();
            } catch (zp5 e) {
                throw e(e, null, false, 4003);
            }
        }
    }

    @Override
    public final int G(dr4 dr4Var) {
        return tk0.b(dr4Var);
    }

    public final boolean K(long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nr5.K(long):boolean");
    }

    public final boolean L(long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nr5.L(long):boolean");
    }

    public final void M() {
        if (!this.d0) {
            return;
        }
        dr4 dr4Var = this.U;
        dr4Var.getClass();
        int b = tk0.b(dr4Var);
        if (b != ny6.a(4, 0, 0, 0) && b != ny6.a(3, 0, 0, 0)) {
            throw e(new Exception("Provided decoder factory can't create decoder for format."), this.U, false, 4005);
        }
        uk0 uk0Var = this.V;
        if (uk0Var != null) {
            uk0Var.release();
        }
        this.V = new uk0(this.K.a);
        this.d0 = false;
    }

    public final void N() {
        this.W = null;
        this.S = (byte) 0;
        this.R = -9223372036854775807L;
        uk0 uk0Var = this.V;
        if (uk0Var != null) {
            uk0Var.release();
            this.V = null;
        }
    }

    @Override
    public final void d(int i, Object obj) {
        if (i == 15 || i != 23) {
            return;
        }
        this.X = (w84) obj;
    }

    @Override
    public final String l() {
        return "ImageRenderer";
    }

    @Override
    public final boolean n() {
        return this.O;
    }

    @Override
    public final boolean o() {
        int i = this.T;
        if (i != 3) {
            if (i != 0 || !this.Z) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final void q() {
        this.U = null;
        this.P = mr5.c;
        this.M.clear();
        N();
    }

    @Override
    public final void r(boolean z, boolean z2) {
        this.T = z2 ? 1 : 0;
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        this.T = Math.min(this.T, 1);
        this.O = false;
        this.N = false;
        this.Y = null;
        this.a0 = null;
        this.b0 = null;
        this.Z = false;
        this.W = null;
        uk0 uk0Var = this.V;
        if (uk0Var != null) {
            uk0Var.flush();
        }
        this.M.clear();
    }

    @Override
    public final void t() {
        N();
    }

    @Override
    public final void v() {
        N();
        this.T = Math.min(this.T, 1);
    }

    @Override
    public final void y(defpackage.dr4[] r5, long r6, long r8, defpackage.s37 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nr5.y(dr4[], long, long, s37):void");
    }
}
