package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;
public final class tpb extends vg0 implements Handler.Callback {
    public final o8f K;
    public final ea3 L;
    public z43 M;
    public final es8 N;
    public boolean O;
    public byte P;
    public gib Q;
    public lib R;
    public mib S;
    public mib T;
    public int U;
    public final Handler V;
    public final y64 W;
    public final ao4 X;
    public boolean Y;
    public boolean Z;
    public np4 a0;
    public long b0;
    public long c0;

    public tpb(y64 y64Var, Looper looper) {
        super(3);
        Handler handler;
        es8 es8Var = iib.A;
        this.W = y64Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = egc.a;
            handler = new Handler(looper, this);
        }
        this.V = handler;
        this.N = es8Var;
        this.K = new o8f((byte) 16);
        this.L = new ea3(1, 0);
        this.X = new ao4((byte) 1, false);
        this.c0 = -9223372036854775807L;
        this.b0 = -9223372036854775807L;
    }

    @Override
    public final void B(long r23, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tpb.B(long, long):void");
    }

    @Override
    public final int G(np4 np4Var) {
        int i;
        boolean equals = Objects.equals(np4Var.t, "application/x-media3-cues");
        String str = np4Var.t;
        if (!equals) {
            es8 es8Var = this.N;
            es8Var.getClass();
            if (!((jnf) es8Var.b).j(np4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                if (oi7.l(str)) {
                    return uv6.a(1, 0, 0, 0);
                }
                return uv6.a(0, 0, 0, 0);
            }
        }
        if (np4Var.X == 0) {
            i = 4;
        } else {
            i = 2;
        }
        return uv6.a(i, 0, 0, 0);
    }

    public final void K() {
        boolean z;
        if (!Objects.equals(this.a0.t, "application/cea-608") && !Objects.equals(this.a0.t, "application/x-mp4-cea-608") && !Objects.equals(this.a0.t, "application/cea-708")) {
            z = false;
        } else {
            z = true;
        }
        String str = this.a0.t;
        if (z) {
            return;
        }
        llb.g(y3f.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        qq5 qq5Var = sq5.b;
        y43 y43Var = new y43(N(this.b0), yc9.e);
        Handler handler = this.V;
        if (handler != null) {
            handler.obtainMessage(1, y43Var).sendToTarget();
        } else {
            P(y43Var);
        }
    }

    public final long M() {
        if (this.U == -1) {
            return Long.MAX_VALUE;
        }
        this.S.getClass();
        if (this.U >= this.S.q()) {
            return Long.MAX_VALUE;
        }
        return this.S.i(this.U);
    }

    public final long N(long j) {
        boolean z;
        if (j != -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        u0f.p(z);
        return j - this.w;
    }

    public final void O() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tpb.O():void");
    }

    public final void P(y43 y43Var) {
        yc9 yc9Var = y43Var.a;
        y64 y64Var = this.W;
        y64Var.a.m.e(27, new yu3(yc9Var, (byte) 13));
        d74 d74Var = y64Var.a;
        d74Var.e0 = y43Var;
        d74Var.m.e(27, new yu3(y43Var, (byte) 10));
    }

    public final void Q() {
        this.R = null;
        this.U = -1;
        mib mibVar = this.S;
        if (mibVar != null) {
            mibVar.release();
            this.S = null;
        }
        mib mibVar2 = this.T;
        if (mibVar2 != null) {
            mibVar2.release();
            this.T = null;
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((y43) message.obj);
            return true;
        }
        llb.c();
        return false;
    }

    @Override
    public final String l() {
        return "TextRenderer";
    }

    @Override
    public final boolean n() {
        return this.Z;
    }

    @Override
    public final boolean o() {
        np4 np4Var = this.a0;
        if (np4Var != null) {
            if (Objects.equals(np4Var.t, "application/x-media3-cues")) {
                z43 z43Var = this.M;
                z43Var.getClass();
                if (z43Var.a(this.b0) == Long.MIN_VALUE) {
                    try {
                        rw9 rw9Var = this.r;
                        rw9Var.getClass();
                        rw9Var.g();
                        return true;
                    } catch (IOException unused) {
                        return false;
                    }
                }
            } else if (!this.Z) {
                if (this.Y) {
                    mib mibVar = this.S;
                    long j = this.b0;
                    if (mibVar == null || mibVar.q() <= 0 || mibVar.i(mibVar.q() - 1) <= j) {
                        mib mibVar2 = this.T;
                        long j2 = this.b0;
                        if ((mibVar2 == null || mibVar2.q() <= 0 || mibVar2.i(mibVar2.q() - 1) <= j2) && this.R != null) {
                            return false;
                        }
                    }
                }
            } else {
                return false;
            }
        }
        return true;
    }

    @Override
    public final void q() {
        this.a0 = null;
        this.c0 = -9223372036854775807L;
        L();
        this.b0 = -9223372036854775807L;
        if (this.Q != null) {
            Q();
            gib gibVar = this.Q;
            gibVar.getClass();
            gibVar.release();
            this.Q = null;
            this.P = (byte) 0;
        }
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        this.b0 = j;
        z43 z43Var = this.M;
        if (z43Var != null) {
            z43Var.clear();
        }
        L();
        this.Y = false;
        this.Z = false;
        this.c0 = -9223372036854775807L;
        np4 np4Var = this.a0;
        if (np4Var != null && !Objects.equals(np4Var.t, "application/x-media3-cues")) {
            if (this.P != 0) {
                Q();
                gib gibVar = this.Q;
                gibVar.getClass();
                gibVar.release();
                this.Q = null;
                this.P = (byte) 0;
                O();
                return;
            }
            Q();
            gib gibVar2 = this.Q;
            gibVar2.getClass();
            gibVar2.flush();
            gibVar2.a(this.x);
        }
    }

    @Override
    public final void y(np4[] np4VarArr, long j, long j2, a27 a27Var) {
        z43 oe9Var;
        np4 np4Var = np4VarArr[0];
        this.a0 = np4Var;
        if (!Objects.equals(np4Var.t, "application/x-media3-cues")) {
            K();
            if (this.Q != null) {
                this.P = (byte) 1;
                return;
            } else {
                O();
                return;
            }
        }
        if (this.a0.U == 1) {
            oe9Var = new k57();
        } else {
            oe9Var = new oe9((byte) 0);
        }
        this.M = oe9Var;
    }
}
