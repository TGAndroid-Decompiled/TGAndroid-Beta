package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;
public final class trb extends sh0 implements Handler.Callback {
    public final qaf K;
    public final rb3 L;
    public n63 M;
    public final xt8 N;
    public boolean O;
    public byte P;
    public ekb Q;
    public jkb R;
    public kkb S;
    public kkb T;
    public int U;
    public final Handler V;
    public final o84 W;
    public final dm4 X;
    public boolean Y;
    public boolean Z;
    public cr4 a0;
    public long b0;
    public long c0;

    public trb(o84 o84Var, Looper looper) {
        super(3);
        Handler handler;
        xt8 xt8Var = gkb.A;
        this.W = o84Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = gic.a;
            handler = new Handler(looper, this);
        }
        this.V = handler;
        this.N = xt8Var;
        this.K = new qaf((byte) 16);
        this.L = new rb3(1, 0);
        this.X = new dm4((byte) 3, false);
        this.c0 = -9223372036854775807L;
        this.b0 = -9223372036854775807L;
    }

    @Override
    public final void B(long r23, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.trb.B(long, long):void");
    }

    @Override
    public final int G(cr4 cr4Var) {
        int i;
        boolean equals = Objects.equals(cr4Var.t, "application/x-media3-cues");
        String str = cr4Var.t;
        if (!equals) {
            xt8 xt8Var = this.N;
            xt8Var.getClass();
            if (!((lpf) xt8Var.b).k(cr4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                if (ik7.l(str)) {
                    return my6.a(1, 0, 0, 0);
                }
                return my6.a(0, 0, 0, 0);
            }
        }
        if (cr4Var.X == 0) {
            i = 4;
        } else {
            i = 2;
        }
        return my6.a(i, 0, 0, 0);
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
        jnb.g(a6f.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        gs5 gs5Var = is5.b;
        m63 m63Var = new m63(N(this.b0), se9.e);
        Handler handler = this.V;
        if (handler != null) {
            handler.obtainMessage(1, m63Var).sendToTarget();
        } else {
            P(m63Var);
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
        v2f.p(z);
        return j - this.w;
    }

    public final void O() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.trb.O():void");
    }

    public final void P(m63 m63Var) {
        se9 se9Var = m63Var.a;
        o84 o84Var = this.W;
        o84Var.a.m.e(27, new iw3(se9Var, (byte) 14));
        t84 t84Var = o84Var.a;
        t84Var.e0 = m63Var;
        t84Var.m.e(27, new iw3(m63Var, (byte) 11));
    }

    public final void Q() {
        this.R = null;
        this.U = -1;
        kkb kkbVar = this.S;
        if (kkbVar != null) {
            kkbVar.release();
            this.S = null;
        }
        kkb kkbVar2 = this.T;
        if (kkbVar2 != null) {
            kkbVar2.release();
            this.T = null;
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((m63) message.obj);
            return true;
        }
        jnb.c();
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
        cr4 cr4Var = this.a0;
        if (cr4Var != null) {
            if (Objects.equals(cr4Var.t, "application/x-media3-cues")) {
                n63 n63Var = this.M;
                n63Var.getClass();
                if (n63Var.a(this.b0) == Long.MIN_VALUE) {
                    try {
                        jy9 jy9Var = this.r;
                        jy9Var.getClass();
                        jy9Var.g();
                        return true;
                    } catch (IOException unused) {
                        return false;
                    }
                }
            } else if (!this.Z) {
                if (this.Y) {
                    kkb kkbVar = this.S;
                    long j = this.b0;
                    if (kkbVar == null || kkbVar.g() <= 0 || kkbVar.d(kkbVar.g() - 1) <= j) {
                        kkb kkbVar2 = this.T;
                        long j2 = this.b0;
                        if ((kkbVar2 == null || kkbVar2.g() <= 0 || kkbVar2.d(kkbVar2.g() - 1) <= j2) && this.R != null) {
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
            ekb ekbVar = this.Q;
            ekbVar.getClass();
            ekbVar.release();
            this.Q = null;
            this.P = (byte) 0;
        }
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        this.b0 = j;
        n63 n63Var = this.M;
        if (n63Var != null) {
            n63Var.clear();
        }
        L();
        this.Y = false;
        this.Z = false;
        this.c0 = -9223372036854775807L;
        cr4 cr4Var = this.a0;
        if (cr4Var != null && !Objects.equals(cr4Var.t, "application/x-media3-cues")) {
            if (this.P != 0) {
                Q();
                ekb ekbVar = this.Q;
                ekbVar.getClass();
                ekbVar.release();
                this.Q = null;
                this.P = (byte) 0;
                O();
                return;
            }
            Q();
            ekb ekbVar2 = this.Q;
            ekbVar2.getClass();
            ekbVar2.flush();
            ekbVar2.a(this.x);
        }
    }

    @Override
    public final void y(cr4[] cr4VarArr, long j, long j2, r37 r37Var) {
        n63 fj2Var;
        cr4 cr4Var = cr4VarArr[0];
        this.a0 = cr4Var;
        if (!Objects.equals(cr4Var.t, "application/x-media3-cues")) {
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
            fj2Var = new b77();
        } else {
            fj2Var = new fj2((byte) 3);
        }
        this.M = fj2Var;
    }
}
