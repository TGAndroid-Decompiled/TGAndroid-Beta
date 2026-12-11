package defpackage;

import android.graphics.Bitmap;
import android.os.Trace;
import java.util.ArrayDeque;
public final class ft5 extends ei0 {
    public final gl0 K;
    public final zb3 L;
    public final ArrayDeque M;
    public boolean N;
    public boolean O;
    public et5 P;
    public long Q;
    public long R;
    public byte S;
    public int T;
    public sr4 U;
    public hl0 V;
    public zb3 W;
    public d94 X;
    public Bitmap Y;
    public boolean Z;
    public cf1 a0;
    public cf1 b0;
    public int c0;
    public boolean d0;

    public ft5(gl0 gl0Var) {
        super(4);
        this.K = gl0Var;
        this.L = new zb3(0, 0);
        this.P = et5.c;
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
                bq4 bq4Var = this.c;
                bq4Var.b();
                zb3 zb3Var = this.L;
                zb3Var.clear();
                int A = A(bq4Var, zb3Var, 2);
                if (A == -5) {
                    sr4 sr4Var = (sr4) bq4Var.c;
                    sr4Var.getClass();
                    this.U = sr4Var;
                    this.d0 = true;
                } else if (A == -4) {
                    g5f.p(zb3Var.isEndOfStream());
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
            } catch (rr5 e) {
                throw e(e, null, false, 4003);
            }
        }
    }

    @Override
    public final int G(sr4 sr4Var) {
        return gl0.a(sr4Var);
    }

    public final boolean K(long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ft5.K(long):boolean");
    }

    public final boolean L(long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ft5.L(long):boolean");
    }

    public final void M() {
        if (!this.d0) {
            return;
        }
        sr4 sr4Var = this.U;
        sr4Var.getClass();
        int a = gl0.a(sr4Var);
        if (a != xz6.a(4, 0, 0, 0) && a != xz6.a(3, 0, 0, 0)) {
            throw e(new Exception("Provided decoder factory can't create decoder for format."), this.U, false, 4005);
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
        this.X = (d94) obj;
    }

    @Override
    public final String i() {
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
        this.P = et5.c;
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
    public final void y(defpackage.sr4[] r5, long r6, long r8, defpackage.b57 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ft5.y(sr4[], long, long, b57):void");
    }
}
