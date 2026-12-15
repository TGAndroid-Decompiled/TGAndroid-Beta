package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;
public final class tvb extends ei0 implements Handler.Callback {
    public final oef K;
    public final nc3 L;
    public j73 M;
    public final hx8 N;
    public boolean O;
    public byte P;
    public dob Q;
    public iob R;
    public job S;
    public job T;
    public int U;
    public final Handler V;
    public final j94 W;
    public final oq4 X;
    public boolean Y;
    public boolean Z;
    public fs4 a0;
    public long b0;
    public long c0;

    public tvb(j94 j94Var, Looper looper) {
        super(3);
        Handler handler;
        hx8 hx8Var = fob.A;
        this.W = j94Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = gmc.a;
            handler = new Handler(looper, this);
        }
        this.V = handler;
        this.N = hx8Var;
        this.K = new oef((byte) 16);
        this.L = new nc3(1, 0);
        this.X = new oq4((byte) 2);
        this.c0 = -9223372036854775807L;
        this.b0 = -9223372036854775807L;
    }

    @Override
    public final void B(long r23, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tvb.B(long, long):void");
    }

    @Override
    public final int G(fs4 fs4Var) {
        int i;
        boolean equals = Objects.equals(fs4Var.t, "application/x-media3-cues");
        String str = fs4Var.t;
        if (!equals) {
            hx8 hx8Var = this.N;
            hx8Var.getClass();
            if (!((ktf) hx8Var.b).g(fs4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                if (qm7.l(str)) {
                    return a37.a(1, 0, 0, 0);
                }
                return a37.a(0, 0, 0, 0);
            }
        }
        if (fs4Var.X == 0) {
            i = 4;
        } else {
            i = 2;
        }
        return a37.a(i, 0, 0, 0);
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
        irb.b(gaf.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        uu5 uu5Var = wu5.b;
        i73 i73Var = new i73(N(this.b0), fi9.e);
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
        a7f.p(z);
        return j - this.w;
    }

    public final void O() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tvb.O():void");
    }

    public final void P(i73 i73Var) {
        fi9 fi9Var = i73Var.a;
        j94 j94Var = this.W;
        j94Var.a.m.e(27, new ex3(fi9Var, (byte) 14));
        o94 o94Var = j94Var.a;
        o94Var.e0 = i73Var;
        o94Var.m.e(27, new ex3(i73Var, (byte) 11));
    }

    public final void Q() {
        this.R = null;
        this.U = -1;
        job jobVar = this.S;
        if (jobVar != null) {
            jobVar.release();
            this.S = null;
        }
        job jobVar2 = this.T;
        if (jobVar2 != null) {
            jobVar2.release();
            this.T = null;
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((i73) message.obj);
            return true;
        }
        irb.a();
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
        fs4 fs4Var = this.a0;
        if (fs4Var != null) {
            if (Objects.equals(fs4Var.t, "application/x-media3-cues")) {
                j73 j73Var = this.M;
                j73Var.getClass();
                if (j73Var.a(this.b0) == Long.MIN_VALUE) {
                    try {
                        u1a u1aVar = this.r;
                        u1aVar.getClass();
                        u1aVar.b();
                        return true;
                    } catch (IOException unused) {
                        return false;
                    }
                }
            } else if (!this.Z) {
                if (this.Y) {
                    job jobVar = this.S;
                    long j = this.b0;
                    if (jobVar == null || jobVar.h() <= 0 || jobVar.d(jobVar.h() - 1) <= j) {
                        job jobVar2 = this.T;
                        long j2 = this.b0;
                        if ((jobVar2 == null || jobVar2.h() <= 0 || jobVar2.d(jobVar2.h() - 1) <= j2) && this.R != null) {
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
            dob dobVar = this.Q;
            dobVar.getClass();
            dobVar.release();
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
        fs4 fs4Var = this.a0;
        if (fs4Var != null && !Objects.equals(fs4Var.t, "application/x-media3-cues")) {
            if (this.P != 0) {
                Q();
                dob dobVar = this.Q;
                dobVar.getClass();
                dobVar.release();
                this.Q = null;
                this.P = (byte) 0;
                O();
                return;
            }
            Q();
            dob dobVar2 = this.Q;
            dobVar2.getClass();
            dobVar2.flush();
            dobVar2.a(this.x);
        }
    }

    @Override
    public final void y(fs4[] fs4VarArr, long j, long j2, w57 w57Var) {
        j73 tq7Var;
        fs4 fs4Var = fs4VarArr[0];
        this.a0 = fs4Var;
        if (!Objects.equals(fs4Var.t, "application/x-media3-cues")) {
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
            tq7Var = new g97();
        } else {
            tq7Var = new tq7((byte) 2);
        }
        this.M = tq7Var;
    }
}
