package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;
public final class brb extends fh0 implements Handler.Callback {
    public final r9f K;
    public final ya3 L;
    public u53 M;
    public final jc9 N;
    public boolean O;
    public byte P;
    public mjb Q;
    public rjb R;
    public sjb S;
    public sjb T;
    public int U;
    public final Handler V;
    public final t74 W;
    public final jl4 X;
    public boolean Y;
    public boolean Z;
    public jq4 a0;
    public long b0;
    public long c0;

    public brb(t74 t74Var, Looper looper) {
        super(3);
        Handler handler;
        jc9 jc9Var = ojb.A;
        this.W = t74Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = mhc.a;
            handler = new Handler(looper, this);
        }
        this.V = handler;
        this.N = jc9Var;
        this.K = new r9f((byte) 16);
        this.L = new ya3(1, 0);
        this.X = new jl4((byte) 3, false);
        this.c0 = -9223372036854775807L;
        this.b0 = -9223372036854775807L;
    }

    @Override
    public final void B(long r23, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.brb.B(long, long):void");
    }

    @Override
    public final int G(jq4 jq4Var) {
        int i;
        boolean equals = Objects.equals(jq4Var.t, "application/x-media3-cues");
        String str = jq4Var.t;
        if (!equals) {
            jc9 jc9Var = this.N;
            jc9Var.getClass();
            if (!((mof) jc9Var.b).i(jq4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                if (pj7.l(str)) {
                    return rw6.a(1, 0, 0, 0);
                }
                return rw6.a(0, 0, 0, 0);
            }
        }
        if (jq4Var.X == 0) {
            i = 4;
        } else {
            i = 2;
        }
        return rw6.a(i, 0, 0, 0);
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
        rmb.g(c5f.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        mr5 mr5Var = or5.b;
        t53 t53Var = new t53(N(this.b0), de9.e);
        Handler handler = this.V;
        if (handler != null) {
            handler.obtainMessage(1, t53Var).sendToTarget();
        } else {
            P(t53Var);
        }
    }

    public final long M() {
        if (this.U == -1) {
            return Long.MAX_VALUE;
        }
        this.S.getClass();
        if (this.U >= this.S.y()) {
            return Long.MAX_VALUE;
        }
        return this.S.u(this.U);
    }

    public final long N(long j) {
        boolean z;
        if (j != -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        y1f.p(z);
        return j - this.w;
    }

    public final void O() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.brb.O():void");
    }

    public final void P(t53 t53Var) {
        de9 de9Var = t53Var.a;
        t74 t74Var = this.W;
        t74Var.a.m.e(27, new ov3(de9Var, (byte) 14));
        y74 y74Var = t74Var.a;
        y74Var.e0 = t53Var;
        y74Var.m.e(27, new ov3(t53Var, (byte) 11));
    }

    public final void Q() {
        this.R = null;
        this.U = -1;
        sjb sjbVar = this.S;
        if (sjbVar != null) {
            sjbVar.release();
            this.S = null;
        }
        sjb sjbVar2 = this.T;
        if (sjbVar2 != null) {
            sjbVar2.release();
            this.T = null;
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((t53) message.obj);
            return true;
        }
        rmb.c();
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
        jq4 jq4Var = this.a0;
        if (jq4Var != null) {
            if (Objects.equals(jq4Var.t, "application/x-media3-cues")) {
                u53 u53Var = this.M;
                u53Var.getClass();
                if (u53Var.a(this.b0) == Long.MIN_VALUE) {
                    try {
                        ux9 ux9Var = this.r;
                        ux9Var.getClass();
                        ux9Var.g();
                        return true;
                    } catch (IOException unused) {
                        return false;
                    }
                }
            } else if (!this.Z) {
                if (this.Y) {
                    sjb sjbVar = this.S;
                    long j = this.b0;
                    if (sjbVar == null || sjbVar.y() <= 0 || sjbVar.u(sjbVar.y() - 1) <= j) {
                        sjb sjbVar2 = this.T;
                        long j2 = this.b0;
                        if ((sjbVar2 == null || sjbVar2.y() <= 0 || sjbVar2.u(sjbVar2.y() - 1) <= j2) && this.R != null) {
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
            mjb mjbVar = this.Q;
            mjbVar.getClass();
            mjbVar.release();
            this.Q = null;
            this.P = (byte) 0;
        }
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        this.b0 = j;
        u53 u53Var = this.M;
        if (u53Var != null) {
            u53Var.clear();
        }
        L();
        this.Y = false;
        this.Z = false;
        this.c0 = -9223372036854775807L;
        jq4 jq4Var = this.a0;
        if (jq4Var != null && !Objects.equals(jq4Var.t, "application/x-media3-cues")) {
            if (this.P != 0) {
                Q();
                mjb mjbVar = this.Q;
                mjbVar.getClass();
                mjbVar.release();
                this.Q = null;
                this.P = (byte) 0;
                O();
                return;
            }
            Q();
            mjb mjbVar2 = this.Q;
            mjbVar2.getClass();
            mjbVar2.flush();
            mjbVar2.a(this.x);
        }
    }

    @Override
    public final void y(jq4[] jq4VarArr, long j, long j2, y27 y27Var) {
        u53 hm4Var;
        jq4 jq4Var = jq4VarArr[0];
        this.a0 = jq4Var;
        if (!Objects.equals(jq4Var.t, "application/x-media3-cues")) {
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
            hm4Var = new i67();
        } else {
            hm4Var = new hm4((byte) 1);
        }
        this.M = hm4Var;
    }
}
