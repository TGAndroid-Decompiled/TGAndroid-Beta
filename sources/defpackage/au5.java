package defpackage;

import android.graphics.Bitmap;
import android.os.Trace;
import java.util.ArrayDeque;
public final class au5 extends ei0 {
    public final gl0 K;
    public final nc3 L;
    public final ArrayDeque M;
    public boolean N;
    public boolean O;
    public zt5 P;
    public long Q;
    public long R;
    public byte S;
    public int T;
    public fs4 U;
    public hl0 V;
    public nc3 W;
    public r94 X;
    public Bitmap Y;
    public boolean Z;
    public gf1 a0;
    public gf1 b0;
    public int c0;
    public boolean d0;

    public au5(gl0 gl0Var) {
        super(4);
        this.K = gl0Var;
        this.L = new nc3(0, 0);
        this.P = zt5.c;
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
                oq4 oq4Var = this.c;
                oq4Var.c();
                nc3 nc3Var = this.L;
                nc3Var.clear();
                int A = A(oq4Var, nc3Var, 2);
                if (A == -5) {
                    fs4 fs4Var = (fs4) oq4Var.c;
                    fs4Var.getClass();
                    this.U = fs4Var;
                    this.d0 = true;
                } else if (A == -4) {
                    a7f.p(nc3Var.isEndOfStream());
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
            } catch (ms5 e) {
                throw h(e, null, false, 4003);
            }
        }
    }

    @Override
    public final int G(fs4 fs4Var) {
        return gl0.c(fs4Var);
    }

    public final boolean K(long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.au5.K(long):boolean");
    }

    public final boolean L(long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.au5.L(long):boolean");
    }

    public final void M() {
        if (!this.d0) {
            return;
        }
        fs4 fs4Var = this.U;
        fs4Var.getClass();
        int c = gl0.c(fs4Var);
        if (c != a37.a(4, 0, 0, 0) && c != a37.a(3, 0, 0, 0)) {
            throw h(new Exception("Provided decoder factory can't create decoder for format."), this.U, false, 4005);
        }
        hl0 hl0Var = this.V;
        if (hl0Var != null) {
            hl0Var.release();
        }
        this.V = new hl0(this.K.a);
        this.d0 = false;
    }

    public final void N() {
        this.W = null;
        this.S = (byte) 0;
        this.R = -9223372036854775807L;
        hl0 hl0Var = this.V;
        if (hl0Var != null) {
            hl0Var.release();
            this.V = null;
        }
    }

    @Override
    public final void d(int i, Object obj) {
        if (i == 15 || i != 23) {
            return;
        }
        this.X = (r94) obj;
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
        this.P = zt5.c;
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
        hl0 hl0Var = this.V;
        if (hl0Var != null) {
            hl0Var.flush();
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
    public final void y(defpackage.fs4[] r5, long r6, long r8, defpackage.w57 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.au5.y(fs4[], long, long, w57):void");
    }
}
