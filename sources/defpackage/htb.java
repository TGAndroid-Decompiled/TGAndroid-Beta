package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;
public final class htb extends th0 implements Handler.Callback {
    public final fcf K;
    public final rb3 L;
    public n63 M;
    public final vp8 N;
    public boolean O;
    public byte P;
    public slb Q;
    public xlb R;
    public ylb S;
    public ylb T;
    public int U;
    public final Handler V;
    public final o84 W;
    public final nm4 X;
    public boolean Y;
    public boolean Z;
    public mr4 a0;
    public long b0;
    public long c0;

    public htb(o84 o84Var, Looper looper) {
        super(3);
        Handler handler;
        vp8 vp8Var = ulb.A;
        this.W = o84Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = wjc.a;
            handler = new Handler(looper, this);
        }
        this.V = handler;
        this.N = vp8Var;
        this.K = new fcf((byte) 16);
        this.L = new rb3(1, 0);
        this.X = new nm4((byte) 3, false);
        this.c0 = -9223372036854775807L;
        this.b0 = -9223372036854775807L;
    }

    @Override
    public final void B(long r23, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.htb.B(long, long):void");
    }

    @Override
    public final int G(mr4 mr4Var) {
        int i;
        boolean equals = Objects.equals(mr4Var.t, "application/x-media3-cues");
        String str = mr4Var.t;
        if (!equals) {
            vp8 vp8Var = this.N;
            vp8Var.getClass();
            if (!((arf) vp8Var.b).i(mr4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                if (uk7.l(str)) {
                    return wx6.a(1, 0, 0, 0);
                }
                return wx6.a(0, 0, 0, 0);
            }
        }
        if (mr4Var.X == 0) {
            i = 4;
        } else {
            i = 2;
        }
        return wx6.a(i, 0, 0, 0);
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
        xob.c(t7f.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        ps5 ps5Var = rs5.b;
        m63 m63Var = new m63(N(this.b0), yf9.e);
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
        if (this.U >= this.S.y()) {
            return Long.MAX_VALUE;
        }
        return this.S.k(this.U);
    }

    public final long N(long j) {
        boolean z;
        if (j != -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        q4f.p(z);
        return j - this.w;
    }

    public final void O() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.htb.O():void");
    }

    public final void P(m63 m63Var) {
        yf9 yf9Var = m63Var.a;
        o84 o84Var = this.W;
        o84Var.a.m.e(27, new kw3(yf9Var, (byte) 14));
        t84 t84Var = o84Var.a;
        t84Var.e0 = m63Var;
        t84Var.m.e(27, new kw3(m63Var, (byte) 11));
    }

    public final void Q() {
        this.R = null;
        this.U = -1;
        ylb ylbVar = this.S;
        if (ylbVar != null) {
            ylbVar.release();
            this.S = null;
        }
        ylb ylbVar2 = this.T;
        if (ylbVar2 != null) {
            ylbVar2.release();
            this.T = null;
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((m63) message.obj);
            return true;
        }
        xob.b();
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
        mr4 mr4Var = this.a0;
        if (mr4Var != null) {
            if (Objects.equals(mr4Var.t, "application/x-media3-cues")) {
                n63 n63Var = this.M;
                n63Var.getClass();
                if (n63Var.a(this.b0) == Long.MIN_VALUE) {
                    try {
                        rz9 rz9Var = this.r;
                        rz9Var.getClass();
                        rz9Var.g();
                        return true;
                    } catch (IOException unused) {
                        return false;
                    }
                }
            } else if (!this.Z) {
                if (this.Y) {
                    ylb ylbVar = this.S;
                    long j = this.b0;
                    if (ylbVar == null || ylbVar.y() <= 0 || ylbVar.k(ylbVar.y() - 1) <= j) {
                        ylb ylbVar2 = this.T;
                        long j2 = this.b0;
                        if ((ylbVar2 == null || ylbVar2.y() <= 0 || ylbVar2.k(ylbVar2.y() - 1) <= j2) && this.R != null) {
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
            slb slbVar = this.Q;
            slbVar.getClass();
            slbVar.release();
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
        mr4 mr4Var = this.a0;
        if (mr4Var != null && !Objects.equals(mr4Var.t, "application/x-media3-cues")) {
            if (this.P != 0) {
                Q();
                slb slbVar = this.Q;
                slbVar.getClass();
                slbVar.release();
                this.Q = null;
                this.P = (byte) 0;
                O();
                return;
            }
            Q();
            slb slbVar2 = this.Q;
            slbVar2.getClass();
            slbVar2.flush();
            slbVar2.a(this.x);
        }
    }

    @Override
    public final void y(mr4[] mr4VarArr, long j, long j2, d47 d47Var) {
        n63 k07Var;
        mr4 mr4Var = mr4VarArr[0];
        this.a0 = mr4Var;
        if (!Objects.equals(mr4Var.t, "application/x-media3-cues")) {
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
            k07Var = new n77();
        } else {
            k07Var = new k07((byte) 1);
        }
        this.M = k07Var;
    }
}
