package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;
public final class otb extends yh0 implements Handler.Callback {
    public final lcf K;
    public final wb3 L;
    public r63 M;
    public final cp8 N;
    public boolean O;
    public byte P;
    public amb Q;
    public fmb R;
    public gmb S;
    public gmb T;
    public int U;
    public final Handler V;
    public final s84 W;
    public final xp4 X;
    public boolean Y;
    public boolean Z;
    public or4 a0;
    public long b0;
    public long c0;

    public otb(s84 s84Var, Looper looper) {
        super(3);
        Handler handler;
        cp8 cp8Var = cmb.A;
        this.W = s84Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = dkc.a;
            handler = new Handler(looper, this);
        }
        this.V = handler;
        this.N = cp8Var;
        this.K = new lcf((byte) 16);
        this.L = new wb3(1, 0);
        this.X = new xp4((byte) 2);
        this.c0 = -9223372036854775807L;
        this.b0 = -9223372036854775807L;
    }

    @Override
    public final void B(long r23, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.otb.B(long, long):void");
    }

    @Override
    public final int G(or4 or4Var) {
        int i;
        boolean equals = Objects.equals(or4Var.t, "application/x-media3-cues");
        String str = or4Var.t;
        if (!equals) {
            cp8 cp8Var = this.N;
            cp8Var.getClass();
            if (!((grf) cp8Var.b).j(or4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                if (al7.l(str)) {
                    return ez6.a(1, 0, 0, 0);
                }
                return ez6.a(0, 0, 0, 0);
            }
        }
        if (or4Var.X == 0) {
            i = 4;
        } else {
            i = 2;
        }
        return ez6.a(i, 0, 0, 0);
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
        fpb.c(y7f.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        ws5 ws5Var = ys5.b;
        q63 q63Var = new q63(N(this.b0), ig9.e);
        Handler handler = this.V;
        if (handler != null) {
            handler.obtainMessage(1, q63Var).sendToTarget();
        } else {
            P(q63Var);
        }
    }

    public final long M() {
        if (this.U == -1) {
            return Long.MAX_VALUE;
        }
        this.S.getClass();
        if (this.U >= this.S.g()) {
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
        u4f.p(z);
        return j - this.w;
    }

    public final void O() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.otb.O():void");
    }

    public final void P(q63 q63Var) {
        ig9 ig9Var = q63Var.a;
        s84 s84Var = this.W;
        s84Var.a.m.e(27, new ow3(ig9Var, (byte) 14));
        x84 x84Var = s84Var.a;
        x84Var.e0 = q63Var;
        x84Var.m.e(27, new ow3(q63Var, (byte) 11));
    }

    public final void Q() {
        this.R = null;
        this.U = -1;
        gmb gmbVar = this.S;
        if (gmbVar != null) {
            gmbVar.release();
            this.S = null;
        }
        gmb gmbVar2 = this.T;
        if (gmbVar2 != null) {
            gmbVar2.release();
            this.T = null;
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((q63) message.obj);
            return true;
        }
        fpb.b();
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
        or4 or4Var = this.a0;
        if (or4Var != null) {
            if (Objects.equals(or4Var.t, "application/x-media3-cues")) {
                r63 r63Var = this.M;
                r63Var.getClass();
                if (r63Var.a(this.b0) == Long.MIN_VALUE) {
                    try {
                        c0a c0aVar = this.r;
                        c0aVar.getClass();
                        c0aVar.f();
                        return true;
                    } catch (IOException unused) {
                        return false;
                    }
                }
            } else if (!this.Z) {
                if (this.Y) {
                    gmb gmbVar = this.S;
                    long j = this.b0;
                    if (gmbVar == null || gmbVar.g() <= 0 || gmbVar.d(gmbVar.g() - 1) <= j) {
                        gmb gmbVar2 = this.T;
                        long j2 = this.b0;
                        if ((gmbVar2 == null || gmbVar2.g() <= 0 || gmbVar2.d(gmbVar2.g() - 1) <= j2) && this.R != null) {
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
            amb ambVar = this.Q;
            ambVar.getClass();
            ambVar.release();
            this.Q = null;
            this.P = (byte) 0;
        }
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        this.b0 = j;
        r63 r63Var = this.M;
        if (r63Var != null) {
            r63Var.clear();
        }
        L();
        this.Y = false;
        this.Z = false;
        this.c0 = -9223372036854775807L;
        or4 or4Var = this.a0;
        if (or4Var != null && !Objects.equals(or4Var.t, "application/x-media3-cues")) {
            if (this.P != 0) {
                Q();
                amb ambVar = this.Q;
                ambVar.getClass();
                ambVar.release();
                this.Q = null;
                this.P = (byte) 0;
                O();
                return;
            }
            Q();
            amb ambVar2 = this.Q;
            ambVar2.getClass();
            ambVar2.flush();
            ambVar2.a(this.x);
        }
    }

    @Override
    public final void y(or4[] or4VarArr, long j, long j2, j47 j47Var) {
        r63 kj2Var;
        or4 or4Var = or4VarArr[0];
        this.a0 = or4Var;
        if (!Objects.equals(or4Var.t, "application/x-media3-cues")) {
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
            kj2Var = new t77();
        } else {
            kj2Var = new kj2((byte) 4);
        }
        this.M = kj2Var;
    }
}
