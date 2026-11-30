package defpackage;

import android.graphics.Bitmap;
import android.os.Trace;
import java.util.ArrayDeque;
public final class so5 extends vg0 {
    public final vj0 K;
    public final ba3 L;
    public final ArrayDeque M;
    public boolean N;
    public boolean O;
    public ro5 P;
    public long Q;
    public long R;
    public byte S;
    public int T;
    public ip4 U;
    public wj0 V;
    public ba3 W;
    public e74 X;
    public Bitmap Y;
    public boolean Z;
    public ud1 a0;
    public ud1 b0;
    public int c0;
    public boolean d0;

    public so5(vj0 vj0Var) {
        super(4);
        this.K = vj0Var;
        this.L = new ba3(0, 0);
        this.P = ro5.c;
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
                vn4 vn4Var = this.c;
                vn4Var.t();
                ba3 ba3Var = this.L;
                ba3Var.clear();
                int A = A(vn4Var, ba3Var, 2);
                if (A == -5) {
                    ip4 ip4Var = (ip4) vn4Var.c;
                    ip4Var.getClass();
                    this.U = ip4Var;
                    this.d0 = true;
                } else if (A == -4) {
                    yye.p(ba3Var.isEndOfStream());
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
            } catch (en5 e) {
                throw e(e, null, false, 4003);
            }
        }
    }

    @Override
    public final int G(ip4 ip4Var) {
        return vj0.e(ip4Var);
    }

    public final boolean K(long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.so5.K(long):boolean");
    }

    public final boolean L(long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.so5.L(long):boolean");
    }

    public final void M() {
        if (!this.d0) {
            return;
        }
        ip4 ip4Var = this.U;
        ip4Var.getClass();
        int e = vj0.e(ip4Var);
        if (e != uv6.a(4, 0, 0, 0) && e != uv6.a(3, 0, 0, 0)) {
            throw e(new Exception("Provided decoder factory can't create decoder for format."), this.U, false, 4005);
        }
        wj0 wj0Var = this.V;
        if (wj0Var != null) {
            wj0Var.release();
        }
        this.V = new wj0(this.K.a);
        this.d0 = false;
    }

    public final void N() {
        this.W = null;
        this.S = (byte) 0;
        this.R = -9223372036854775807L;
        wj0 wj0Var = this.V;
        if (wj0Var != null) {
            wj0Var.release();
            this.V = null;
        }
    }

    @Override
    public final void d(int i, Object obj) {
        if (i == 15 || i != 23) {
            return;
        }
        this.X = (e74) obj;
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
        this.P = ro5.c;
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
        wj0 wj0Var = this.V;
        if (wj0Var != null) {
            wj0Var.flush();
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
    public final void y(defpackage.ip4[] r5, long r6, long r8, defpackage.z07 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.so5.y(ip4[], long, long, z07):void");
    }
}
