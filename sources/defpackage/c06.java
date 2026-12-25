package defpackage;

import android.graphics.Bitmap;
import android.os.Trace;
import java.util.ArrayDeque;
public final class c06 extends qj0 {
    public final rm0 N;
    public final ze3 O;
    public final ArrayDeque P;
    public boolean Q;
    public boolean R;
    public b06 S;
    public long T;
    public long U;
    public byte V;
    public int W;
    public gx4 X;
    public sm0 Y;
    public ze3 Z;
    public be4 a0;
    public Bitmap b0;
    public boolean c0;
    public ug1 d0;
    public ug1 e0;
    public int f0;
    public boolean g0;

    public c06(rm0 rm0Var) {
        super(4);
        this.N = rm0Var;
        this.O = new ze3(0, 0);
        this.S = b06.c;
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
                yi4 yi4Var = this.c;
                yi4Var.k();
                ze3 ze3Var = this.O;
                ze3Var.clear();
                int A = A(yi4Var, ze3Var, 2);
                if (A == -5) {
                    gx4 gx4Var = (gx4) yi4Var.c;
                    gx4Var.getClass();
                    this.X = gx4Var;
                    this.g0 = true;
                } else if (A == -4) {
                    tjf.q(ze3Var.isEndOfStream());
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
            } catch (py5 e) {
                throw e(e, null, false, 4003);
            }
        }
    }

    @Override
    public final int G(gx4 gx4Var) {
        return rm0.b(gx4Var);
    }

    public final boolean K(long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c06.K(long):boolean");
    }

    public final boolean L(long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c06.L(long):boolean");
    }

    public final void M() {
        if (!this.g0) {
            return;
        }
        gx4 gx4Var = this.X;
        gx4Var.getClass();
        int b = rm0.b(gx4Var);
        if (b != hd9.b(4, 0, 0, 0) && b != hd9.b(3, 0, 0, 0)) {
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
        this.a0 = (be4) obj;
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
        this.S = b06.c;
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
    public final void y(defpackage.gx4[] r5, long r6, long r8, defpackage.qc7 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c06.y(gx4[], long, long, qc7):void");
    }
}
