package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;
public final class awb extends ei0 implements Handler.Callback {
    public final yef K;
    public final nc3 L;
    public j73 M;
    public final kx8 N;
    public boolean O;
    public byte P;
    public kob Q;
    public pob R;
    public qob S;
    public qob T;
    public int U;
    public final Handler V;
    public final l94 W;
    public final qq4 X;
    public boolean Y;
    public boolean Z;
    public hs4 a0;
    public long b0;
    public long c0;

    public awb(l94 l94Var, Looper looper) {
        super(3);
        Handler handler;
        kx8 kx8Var = mob.A;
        this.W = l94Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = nmc.a;
            handler = new Handler(looper, this);
        }
        this.V = handler;
        this.N = kx8Var;
        this.K = new yef((byte) 16);
        this.L = new nc3(1, 0);
        this.X = new qq4((byte) 2);
        this.c0 = -9223372036854775807L;
        this.b0 = -9223372036854775807L;
    }

    @Override
    public final void B(long r23, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.awb.B(long, long):void");
    }

    @Override
    public final int G(hs4 hs4Var) {
        int i;
        boolean equals = Objects.equals(hs4Var.t, "application/x-media3-cues");
        String str = hs4Var.t;
        if (!equals) {
            kx8 kx8Var = this.N;
            kx8Var.getClass();
            if (!((utf) kx8Var.b).g(hs4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                if (tm7.l(str)) {
                    return d37.a(1, 0, 0, 0);
                }
                return d37.a(0, 0, 0, 0);
            }
        }
        if (hs4Var.X == 0) {
            i = 4;
        } else {
            i = 2;
        }
        return d37.a(i, 0, 0, 0);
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
        prb.b(qaf.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        wu5 wu5Var = yu5.b;
        i73 i73Var = new i73(N(this.b0), ii9.e);
        Handler handler = this.V;
        if (handler != null) {
            handler.obtainMessage(1, i73Var).sendToTarget();
        } else {
            P(i73Var);
        }
    }

    public final long M() {
        if (this.U == -1) {
            return Long.MAX_VALUE;
        }
        this.S.getClass();
        if (this.U >= this.S.h()) {
            return Long.MAX_VALUE;
        }
        return this.S.d(this.U);
    }

    public final long N(long j) {
        boolean z;
        if (j != -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        k7f.p(z);
        return j - this.w;
    }

    public final void O() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.awb.O():void");
    }

    public final void P(i73 i73Var) {
        ii9 ii9Var = i73Var.a;
        l94 l94Var = this.W;
        l94Var.a.m.e(27, new gx3(ii9Var, (byte) 14));
        q94 q94Var = l94Var.a;
        q94Var.e0 = i73Var;
        q94Var.m.e(27, new gx3(i73Var, (byte) 11));
    }

    public final void Q() {
        this.R = null;
        this.U = -1;
        qob qobVar = this.S;
        if (qobVar != null) {
            qobVar.release();
            this.S = null;
        }
        qob qobVar2 = this.T;
        if (qobVar2 != null) {
            qobVar2.release();
            this.T = null;
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((i73) message.obj);
            return true;
        }
        prb.a();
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
        hs4 hs4Var = this.a0;
        if (hs4Var != null) {
            if (Objects.equals(hs4Var.t, "application/x-media3-cues")) {
                j73 j73Var = this.M;
                j73Var.getClass();
                if (j73Var.a(this.b0) == Long.MIN_VALUE) {
                    try {
                        x1a x1aVar = this.r;
                        x1aVar.getClass();
                        x1aVar.b();
                        return true;
                    } catch (IOException unused) {
                        return false;
                    }
                }
            } else if (!this.Z) {
                if (this.Y) {
                    qob qobVar = this.S;
                    long j = this.b0;
                    if (qobVar == null || qobVar.h() <= 0 || qobVar.d(qobVar.h() - 1) <= j) {
                        qob qobVar2 = this.T;
                        long j2 = this.b0;
                        if ((qobVar2 == null || qobVar2.h() <= 0 || qobVar2.d(qobVar2.h() - 1) <= j2) && this.R != null) {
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
            kob kobVar = this.Q;
            kobVar.getClass();
            kobVar.release();
            this.Q = null;
            this.P = (byte) 0;
        }
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        this.b0 = j;
        j73 j73Var = this.M;
        if (j73Var != null) {
            j73Var.clear();
        }
        L();
        this.Y = false;
        this.Z = false;
        this.c0 = -9223372036854775807L;
        hs4 hs4Var = this.a0;
        if (hs4Var != null && !Objects.equals(hs4Var.t, "application/x-media3-cues")) {
            if (this.P != 0) {
                Q();
                kob kobVar = this.Q;
                kobVar.getClass();
                kobVar.release();
                this.Q = null;
                this.P = (byte) 0;
                O();
                return;
            }
            Q();
            kob kobVar2 = this.Q;
            kobVar2.getClass();
            kobVar2.flush();
            kobVar2.a(this.x);
        }
    }

    @Override
    public final void y(hs4[] hs4VarArr, long j, long j2, z57 z57Var) {
        j73 wq7Var;
        hs4 hs4Var = hs4VarArr[0];
        this.a0 = hs4Var;
        if (!Objects.equals(hs4Var.t, "application/x-media3-cues")) {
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
            wq7Var = new j97();
        } else {
            wq7Var = new wq7((byte) 2);
        }
        this.M = wq7Var;
    }
}
