package defpackage;

import android.graphics.Bitmap;
import android.os.Trace;
import java.util.ArrayDeque;
public final class cs5 extends yh0 {
    public final al0 K;
    public final wb3 L;
    public final ArrayDeque M;
    public boolean N;
    public boolean O;
    public bs5 P;
    public long Q;
    public long R;
    public byte S;
    public int T;
    public or4 U;
    public bl0 V;
    public wb3 W;
    public a94 X;
    public Bitmap Y;
    public boolean Z;
    public xe1 a0;
    public xe1 b0;
    public int c0;
    public boolean d0;

    public cs5(al0 al0Var) {
        super(4);
        this.K = al0Var;
        this.L = new wb3(0, 0);
        this.P = bs5.c;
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
                xp4 xp4Var = this.c;
                xp4Var.b();
                wb3 wb3Var = this.L;
                wb3Var.clear();
                int A = A(xp4Var, wb3Var, 2);
                if (A == -5) {
                    or4 or4Var = (or4) xp4Var.c;
                    or4Var.getClass();
                    this.U = or4Var;
                    this.d0 = true;
                } else if (A == -4) {
                    u4f.p(wb3Var.isEndOfStream());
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
            } catch (oq5 e) {
                throw e(e, null, false, 4003);
            }
        }
    }

    @Override
    public final int G(or4 or4Var) {
        return al0.a(or4Var);
    }

    public final boolean K(long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cs5.K(long):boolean");
    }

    public final boolean L(long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cs5.L(long):boolean");
    }

    public final void M() {
        if (!this.d0) {
            return;
        }
        or4 or4Var = this.U;
        or4Var.getClass();
        int a = al0.a(or4Var);
        if (a != ez6.a(4, 0, 0, 0) && a != ez6.a(3, 0, 0, 0)) {
            throw e(new Exception("Provided decoder factory can't create decoder for format."), this.U, false, 4005);
        }
        bl0 bl0Var = this.V;
        if (bl0Var != null) {
            bl0Var.release();
        }
        this.V = new bl0(this.K.a);
        this.d0 = false;
    }

    public final void N() {
        this.W = null;
        this.S = (byte) 0;
        this.R = -9223372036854775807L;
        bl0 bl0Var = this.V;
        if (bl0Var != null) {
            bl0Var.release();
            this.V = null;
        }
    }

    @Override
    public final void d(int i, Object obj) {
        if (i == 15 || i != 23) {
            return;
        }
        this.X = (a94) obj;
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
        this.P = bs5.c;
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
        bl0 bl0Var = this.V;
        if (bl0Var != null) {
            bl0Var.flush();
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
    public final void y(defpackage.or4[] r5, long r6, long r8, defpackage.j47 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cs5.y(or4[], long, long, j47):void");
    }
}
