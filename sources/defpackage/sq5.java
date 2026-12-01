package defpackage;

import android.graphics.Bitmap;
import android.os.Trace;
import java.util.ArrayDeque;
public final class sq5 extends fh0 {
    public final gk0 K;
    public final ya3 L;
    public final ArrayDeque M;
    public boolean N;
    public boolean O;
    public rq5 P;
    public long Q;
    public long R;
    public byte S;
    public int T;
    public jq4 U;
    public hk0 V;
    public ya3 W;
    public b84 X;
    public Bitmap Y;
    public boolean Z;
    public ge1 a0;
    public ge1 b0;
    public int c0;
    public boolean d0;

    public sq5(gk0 gk0Var) {
        super(4);
        this.K = gk0Var;
        this.L = new ya3(0, 0);
        this.P = rq5.c;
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
                jl4 jl4Var = this.c;
                jl4Var.g();
                ya3 ya3Var = this.L;
                ya3Var.clear();
                int A = A(jl4Var, ya3Var, 2);
                if (A == -5) {
                    jq4 jq4Var = (jq4) jl4Var.c;
                    jq4Var.getClass();
                    this.U = jq4Var;
                    this.d0 = true;
                } else if (A == -4) {
                    y1f.p(ya3Var.isEndOfStream());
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
            } catch (ep5 e) {
                throw e(e, null, false, 4003);
            }
        }
    }

    @Override
    public final int G(jq4 jq4Var) {
        return gk0.b(jq4Var);
    }

    public final boolean K(long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sq5.K(long):boolean");
    }

    public final boolean L(long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sq5.L(long):boolean");
    }

    public final void M() {
        if (!this.d0) {
            return;
        }
        jq4 jq4Var = this.U;
        jq4Var.getClass();
        int b = gk0.b(jq4Var);
        if (b != rw6.a(4, 0, 0, 0) && b != rw6.a(3, 0, 0, 0)) {
            throw e(new Exception("Provided decoder factory can't create decoder for format."), this.U, false, 4005);
        }
        hk0 hk0Var = this.V;
        if (hk0Var != null) {
            hk0Var.release();
        }
        this.V = new hk0(this.K.a);
        this.d0 = false;
    }

    public final void N() {
        this.W = null;
        this.S = (byte) 0;
        this.R = -9223372036854775807L;
        hk0 hk0Var = this.V;
        if (hk0Var != null) {
            hk0Var.release();
            this.V = null;
        }
    }

    @Override
    public final void d(int i, Object obj) {
        if (i == 15 || i != 23) {
            return;
        }
        this.X = (b84) obj;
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
        this.P = rq5.c;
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
        hk0 hk0Var = this.V;
        if (hk0Var != null) {
            hk0Var.flush();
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
    public final void y(defpackage.jq4[] r5, long r6, long r8, defpackage.y27 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sq5.y(jq4[], long, long, y27):void");
    }
}
