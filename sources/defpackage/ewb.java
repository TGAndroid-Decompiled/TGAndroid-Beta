package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;
public final class ewb extends ei0 implements Handler.Callback {
    public final cff K;
    public final nc3 L;
    public j73 M;
    public final nx8 N;
    public boolean O;
    public byte P;
    public pob Q;
    public uob R;
    public vob S;
    public vob T;
    public int U;
    public final Handler V;
    public final m94 W;
    public final rq4 X;
    public boolean Y;
    public boolean Z;
    public is4 a0;
    public long b0;
    public long c0;

    public ewb(m94 m94Var, Looper looper) {
        super(3);
        Handler handler;
        nx8 nx8Var = rob.A;
        this.W = m94Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = smc.a;
            handler = new Handler(looper, this);
        }
        this.V = handler;
        this.N = nx8Var;
        this.K = new cff((byte) 16);
        this.L = new nc3(1, 0);
        this.X = new rq4((byte) 2);
        this.c0 = -9223372036854775807L;
        this.b0 = -9223372036854775807L;
    }

    @Override
    public final void B(long r23, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ewb.B(long, long):void");
    }

    @Override
    public final int G(is4 is4Var) {
        int i;
        boolean equals = Objects.equals(is4Var.t, "application/x-media3-cues");
        String str = is4Var.t;
        if (!equals) {
            nx8 nx8Var = this.N;
            nx8Var.getClass();
            if (!((ytf) nx8Var.b).g(is4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                if (wm7.l(str)) {
                    return g37.a(1, 0, 0, 0);
                }
                return g37.a(0, 0, 0, 0);
            }
        }
        if (is4Var.X == 0) {
            i = 4;
        } else {
            i = 2;
        }
        return g37.a(i, 0, 0, 0);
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
        vrb.b(uaf.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        zu5 zu5Var = bv5.b;
        i73 i73Var = new i73(N(this.b0), li9.e);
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
        o7f.p(z);
        return j - this.w;
    }

    public final void O() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ewb.O():void");
    }

    public final void P(i73 i73Var) {
        li9 li9Var = i73Var.a;
        m94 m94Var = this.W;
        m94Var.a.m.e(27, new hx3(li9Var, (byte) 14));
        r94 r94Var = m94Var.a;
        r94Var.e0 = i73Var;
        r94Var.m.e(27, new hx3(i73Var, (byte) 11));
    }

    public final void Q() {
        this.R = null;
        this.U = -1;
        vob vobVar = this.S;
        if (vobVar != null) {
            vobVar.release();
            this.S = null;
        }
        vob vobVar2 = this.T;
        if (vobVar2 != null) {
            vobVar2.release();
            this.T = null;
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((i73) message.obj);
            return true;
        }
        vrb.a();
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
                        a2a a2aVar = this.r;
                        a2aVar.getClass();
                        a2aVar.b();
                        return true;
                    } catch (IOException unused) {
                        return false;
                    }
                }
            } else if (!this.Z) {
                if (this.Y) {
                    vob vobVar = this.S;
                    long j = this.b0;
                    if (vobVar == null || vobVar.h() <= 0 || vobVar.d(vobVar.h() - 1) <= j) {
                        vob vobVar2 = this.T;
                        long j2 = this.b0;
                        if ((vobVar2 == null || vobVar2.h() <= 0 || vobVar2.d(vobVar2.h() - 1) <= j2) && this.R != null) {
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
            pob pobVar = this.Q;
            pobVar.getClass();
            pobVar.release();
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
                pob pobVar = this.Q;
                pobVar.getClass();
                pobVar.release();
                this.Q = null;
                this.P = (byte) 0;
                O();
                return;
            }
            Q();
            pob pobVar2 = this.Q;
            pobVar2.getClass();
            pobVar2.flush();
            pobVar2.a(this.x);
        }
    }

    @Override
    public final void y(is4[] is4VarArr, long j, long j2, c67 c67Var) {
        j73 zq7Var;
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
            zq7Var = new m97();
        } else {
            zq7Var = new zq7((byte) 2);
        }
        this.M = zq7Var;
    }
}
