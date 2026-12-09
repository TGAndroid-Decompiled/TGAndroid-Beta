package defpackage;

import android.graphics.Bitmap;
import android.os.Trace;
import java.util.ArrayDeque;
public final class gt5 extends di0 {
    public final fl0 K;
    public final bc3 L;
    public final ArrayDeque M;
    public boolean N;
    public boolean O;
    public ft5 P;
    public long Q;
    public long R;
    public byte S;
    public int T;
    public ur4 U;
    public gl0 V;
    public bc3 W;
    public e94 X;
    public Bitmap Y;
    public boolean Z;
    public df1 a0;
    public df1 b0;
    public int c0;
    public boolean d0;

    public gt5(fl0 fl0Var) {
        super(4);
        this.K = fl0Var;
        this.L = new bc3(0, 0);
        this.P = ft5.c;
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
                dq4 dq4Var = this.c;
                dq4Var.b();
                bc3 bc3Var = this.L;
                bc3Var.clear();
                int A = A(dq4Var, bc3Var, 2);
                if (A == -5) {
                    ur4 ur4Var = (ur4) dq4Var.c;
                    ur4Var.getClass();
                    this.U = ur4Var;
                    this.d0 = true;
                } else if (A == -4) {
                    p5f.p(bc3Var.isEndOfStream());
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
            } catch (sr5 e) {
                throw e(e, null, false, 4003);
            }
        }
    }

    @Override
    public final int G(ur4 ur4Var) {
        return fl0.a(ur4Var);
    }

    public final boolean K(long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gt5.K(long):boolean");
    }

    public final boolean L(long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gt5.L(long):boolean");
    }

    public final void M() {
        if (!this.d0) {
            return;
        }
        ur4 ur4Var = this.U;
        ur4Var.getClass();
        int a = fl0.a(ur4Var);
        if (a != j07.a(4, 0, 0, 0) && a != j07.a(3, 0, 0, 0)) {
            throw e(new Exception("Provided decoder factory can't create decoder for format."), this.U, false, 4005);
        }
        gl0 gl0Var = this.V;
        if (gl0Var != null) {
            gl0Var.release();
        }
        this.V = new gl0(this.K.a);
        this.d0 = false;
    }

    public final void N() {
        this.W = null;
        this.S = (byte) 0;
        this.R = -9223372036854775807L;
        gl0 gl0Var = this.V;
        if (gl0Var != null) {
            gl0Var.release();
            this.V = null;
        }
    }

    @Override
    public final void d(int i, Object obj) {
        if (i == 15 || i != 23) {
            return;
        }
        this.X = (e94) obj;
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
        this.P = ft5.c;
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
        gl0 gl0Var = this.V;
        if (gl0Var != null) {
            gl0Var.flush();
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
    public final void y(defpackage.ur4[] r5, long r6, long r8, defpackage.n57 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gt5.y(ur4[], long, long, n57):void");
    }
}
