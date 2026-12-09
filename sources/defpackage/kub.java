package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;
public final class kub extends di0 implements Handler.Callback {
    public final edf K;
    public final bc3 L;
    public x63 M;
    public final sm9 N;
    public boolean O;
    public byte P;
    public wmb Q;
    public bnb R;
    public cnb S;
    public cnb T;
    public int U;
    public final Handler V;
    public final w84 W;
    public final dq4 X;
    public boolean Y;
    public boolean Z;
    public ur4 a0;
    public long b0;
    public long c0;

    public kub(w84 w84Var, Looper looper) {
        super(3);
        Handler handler;
        sm9 sm9Var = ymb.A;
        this.W = w84Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = wkc.a;
            handler = new Handler(looper, this);
        }
        this.V = handler;
        this.N = sm9Var;
        this.K = new edf((byte) 16);
        this.L = new bc3(1, 0);
        this.X = new dq4((byte) 2);
        this.c0 = -9223372036854775807L;
        this.b0 = -9223372036854775807L;
    }

    @Override
    public final void B(long r23, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kub.B(long, long):void");
    }

    @Override
    public final int G(ur4 ur4Var) {
        int i;
        boolean equals = Objects.equals(ur4Var.t, "application/x-media3-cues");
        String str = ur4Var.t;
        if (!equals) {
            sm9 sm9Var = this.N;
            sm9Var.getClass();
            if (!((zrf) sm9Var.b).j(ur4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                if (gm7.l(str)) {
                    return j07.a(1, 0, 0, 0);
                }
                return j07.a(0, 0, 0, 0);
            }
        }
        if (ur4Var.X == 0) {
            i = 4;
        } else {
            i = 2;
        }
        return j07.a(i, 0, 0, 0);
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
        bqb.d(t8f.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        au5 au5Var = cu5.b;
        w63 w63Var = new w63(N(this.b0), mh9.e);
        Handler handler = this.V;
        if (handler != null) {
            handler.obtainMessage(1, w63Var).sendToTarget();
        } else {
            P(w63Var);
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
        p5f.p(z);
        return j - this.w;
    }

    public final void O() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kub.O():void");
    }

    public final void P(w63 w63Var) {
        mh9 mh9Var = w63Var.a;
        w84 w84Var = this.W;
        w84Var.a.m.e(27, new nw3(mh9Var, (byte) 15));
        b94 b94Var = w84Var.a;
        b94Var.e0 = w63Var;
        b94Var.m.e(27, new nw3(w63Var, (byte) 12));
    }

    public final void Q() {
        this.R = null;
        this.U = -1;
        cnb cnbVar = this.S;
        if (cnbVar != null) {
            cnbVar.release();
            this.S = null;
        }
        cnb cnbVar2 = this.T;
        if (cnbVar2 != null) {
            cnbVar2.release();
            this.T = null;
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((w63) message.obj);
            return true;
        }
        bqb.b();
        return false;
    }

    @Override
    public final String i() {
        return "TextRenderer";
    }

    @Override
    public final boolean n() {
        return this.Z;
    }

    @Override
    public final boolean o() {
        ur4 ur4Var = this.a0;
        if (ur4Var != null) {
            if (Objects.equals(ur4Var.t, "application/x-media3-cues")) {
                x63 x63Var = this.M;
                x63Var.getClass();
                if (x63Var.a(this.b0) == Long.MIN_VALUE) {
                    try {
                        x0a x0aVar = this.r;
                        x0aVar.getClass();
                        x0aVar.f();
                        return true;
                    } catch (IOException unused) {
                        return false;
                    }
                }
            } else if (!this.Z) {
                if (this.Y) {
                    cnb cnbVar = this.S;
                    long j = this.b0;
                    if (cnbVar == null || cnbVar.q() <= 0 || cnbVar.i(cnbVar.q() - 1) <= j) {
                        cnb cnbVar2 = this.T;
                        long j2 = this.b0;
                        if ((cnbVar2 == null || cnbVar2.q() <= 0 || cnbVar2.i(cnbVar2.q() - 1) <= j2) && this.R != null) {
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
            wmb wmbVar = this.Q;
            wmbVar.getClass();
            wmbVar.release();
            this.Q = null;
            this.P = (byte) 0;
        }
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        this.b0 = j;
        x63 x63Var = this.M;
        if (x63Var != null) {
            x63Var.clear();
        }
        L();
        this.Y = false;
        this.Z = false;
        this.c0 = -9223372036854775807L;
        ur4 ur4Var = this.a0;
        if (ur4Var != null && !Objects.equals(ur4Var.t, "application/x-media3-cues")) {
            if (this.P != 0) {
                Q();
                wmb wmbVar = this.Q;
                wmbVar.getClass();
                wmbVar.release();
                this.Q = null;
                this.P = (byte) 0;
                O();
                return;
            }
            Q();
            wmb wmbVar2 = this.Q;
            wmbVar2.getClass();
            wmbVar2.flush();
            wmbVar2.a(this.x);
        }
    }

    @Override
    public final void y(ur4[] ur4VarArr, long j, long j2, n57 n57Var) {
        x63 kq7Var;
        ur4 ur4Var = ur4VarArr[0];
        this.a0 = ur4Var;
        if (!Objects.equals(ur4Var.t, "application/x-media3-cues")) {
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
            kq7Var = new x87();
        } else {
            kq7Var = new kq7((byte) 2);
        }
        this.M = kq7Var;
    }
}
