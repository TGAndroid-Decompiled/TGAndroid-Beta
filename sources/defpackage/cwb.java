package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;
public final class cwb extends ei0 implements Handler.Callback {
    public final aff K;
    public final nc3 L;
    public j73 M;
    public final lx8 N;
    public boolean O;
    public byte P;
    public nob Q;
    public sob R;
    public tob S;
    public tob T;
    public int U;
    public final Handler V;
    public final m94 W;
    public final rq4 X;
    public boolean Y;
    public boolean Z;
    public is4 a0;
    public long b0;
    public long c0;

    public cwb(m94 m94Var, Looper looper) {
        super(3);
        Handler handler;
        lx8 lx8Var = pob.A;
        this.W = m94Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = pmc.a;
            handler = new Handler(looper, this);
        }
        this.V = handler;
        this.N = lx8Var;
        this.K = new aff((byte) 16);
        this.L = new nc3(1, 0);
        this.X = new rq4((byte) 2);
        this.c0 = -9223372036854775807L;
        this.b0 = -9223372036854775807L;
    }

    @Override
    public final void B(long r23, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cwb.B(long, long):void");
    }

    @Override
    public final int G(is4 is4Var) {
        int i;
        boolean equals = Objects.equals(is4Var.t, "application/x-media3-cues");
        String str = is4Var.t;
        if (!equals) {
            lx8 lx8Var = this.N;
            lx8Var.getClass();
            if (!((wtf) lx8Var.b).g(is4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                if (um7.l(str)) {
                    return e37.a(1, 0, 0, 0);
                }
                return e37.a(0, 0, 0, 0);
            }
        }
        if (is4Var.X == 0) {
            i = 4;
        } else {
            i = 2;
        }
        return e37.a(i, 0, 0, 0);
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
        trb.b(saf.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        xu5 xu5Var = zu5.b;
        i73 i73Var = new i73(N(this.b0), ji9.e);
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
        m7f.p(z);
        return j - this.w;
    }

    public final void O() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cwb.O():void");
    }

    public final void P(i73 i73Var) {
        ji9 ji9Var = i73Var.a;
        m94 m94Var = this.W;
        m94Var.a.m.e(27, new hx3(ji9Var, (byte) 14));
        r94 r94Var = m94Var.a;
        r94Var.e0 = i73Var;
        r94Var.m.e(27, new hx3(i73Var, (byte) 11));
    }

    public final void Q() {
        this.R = null;
        this.U = -1;
        tob tobVar = this.S;
        if (tobVar != null) {
            tobVar.release();
            this.S = null;
        }
        tob tobVar2 = this.T;
        if (tobVar2 != null) {
            tobVar2.release();
            this.T = null;
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((i73) message.obj);
            return true;
        }
        trb.a();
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
        is4 is4Var = this.a0;
        if (is4Var != null) {
            if (Objects.equals(is4Var.t, "application/x-media3-cues")) {
                j73 j73Var = this.M;
                j73Var.getClass();
                if (j73Var.a(this.b0) == Long.MIN_VALUE) {
                    try {
                        y1a y1aVar = this.r;
                        y1aVar.getClass();
                        y1aVar.b();
                        return true;
                    } catch (IOException unused) {
                        return false;
                    }
                }
            } else if (!this.Z) {
                if (this.Y) {
                    tob tobVar = this.S;
                    long j = this.b0;
                    if (tobVar == null || tobVar.h() <= 0 || tobVar.d(tobVar.h() - 1) <= j) {
                        tob tobVar2 = this.T;
                        long j2 = this.b0;
                        if ((tobVar2 == null || tobVar2.h() <= 0 || tobVar2.d(tobVar2.h() - 1) <= j2) && this.R != null) {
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
            nob nobVar = this.Q;
            nobVar.getClass();
            nobVar.release();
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
        is4 is4Var = this.a0;
        if (is4Var != null && !Objects.equals(is4Var.t, "application/x-media3-cues")) {
            if (this.P != 0) {
                Q();
                nob nobVar = this.Q;
                nobVar.getClass();
                nobVar.release();
                this.Q = null;
                this.P = (byte) 0;
                O();
                return;
            }
            Q();
            nob nobVar2 = this.Q;
            nobVar2.getClass();
            nobVar2.flush();
            nobVar2.a(this.x);
        }
    }

    @Override
    public final void y(is4[] is4VarArr, long j, long j2, a67 a67Var) {
        j73 xq7Var;
        is4 is4Var = is4VarArr[0];
        this.a0 = is4Var;
        if (!Objects.equals(is4Var.t, "application/x-media3-cues")) {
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
            xq7Var = new k97();
        } else {
            xq7Var = new xq7((byte) 2);
        }
        this.M = xq7Var;
    }
}
