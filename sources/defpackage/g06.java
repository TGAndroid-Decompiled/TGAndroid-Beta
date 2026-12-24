package defpackage;

import android.graphics.Bitmap;
import android.os.Trace;
import java.util.ArrayDeque;
public final class g06 extends qj0 {
    public final rm0 N;
    public final bf3 O;
    public final ArrayDeque P;
    public boolean Q;
    public boolean R;
    public f06 S;
    public long T;
    public long U;
    public byte V;
    public int W;
    public ix4 X;
    public sm0 Y;
    public bf3 Z;
    public de4 a0;
    public Bitmap b0;
    public boolean c0;
    public wg1 d0;
    public wg1 e0;
    public int f0;
    public boolean g0;

    public g06(rm0 rm0Var) {
        super(4);
        this.N = rm0Var;
        this.O = new bf3(0, 0);
        this.S = f06.c;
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
                aj4 aj4Var = this.c;
                aj4Var.k();
                bf3 bf3Var = this.O;
                bf3Var.clear();
                int A = A(aj4Var, bf3Var, 2);
                if (A == -5) {
                    ix4 ix4Var = (ix4) aj4Var.c;
                    ix4Var.getClass();
                    this.X = ix4Var;
                    this.g0 = true;
                } else if (A == -4) {
                    alf.q(bf3Var.isEndOfStream());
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
            } catch (ty5 e) {
                throw e(e, null, false, 4003);
            }
        }
    }

    @Override
    public final int G(ix4 ix4Var) {
        return rm0.b(ix4Var);
    }

    public final boolean K(long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g06.K(long):boolean");
    }

    public final boolean L(long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g06.L(long):boolean");
    }

    public final void M() {
        if (!this.g0) {
            return;
        }
        ix4 ix4Var = this.X;
        ix4Var.getClass();
        int b = rm0.b(ix4Var);
        if (b != dg9.b(4, 0, 0, 0) && b != dg9.b(3, 0, 0, 0)) {
            throw e(new Exception("Provided decoder factory can't create decoder for format."), this.X, false, 4005);
        }
        sm0 sm0Var = this.Y;
        if (sm0Var != null) {
            sm0Var.release();
        }
        this.Y = new sm0(this.N.a);
        this.g0 = false;
    }

    public final void N() {
        this.Z = null;
        this.V = (byte) 0;
        this.U = -9223372036854775807L;
        sm0 sm0Var = this.Y;
        if (sm0Var != null) {
            sm0Var.release();
            this.Y = null;
        }
    }

    @Override
    public final void d(int i, Object obj) {
        if (i == 15 || i != 23) {
            return;
        }
        this.a0 = (de4) obj;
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
        this.S = f06.c;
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
        sm0 sm0Var = this.Y;
        if (sm0Var != null) {
            sm0Var.flush();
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
    public final void y(defpackage.ix4[] r5, long r6, long r8, defpackage.fd7 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g06.y(ix4[], long, long, fd7):void");
    }
}
