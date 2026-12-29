package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;
public final class tje extends ui0 implements Handler.Callback {
    public final fm5 N;
    public final xb3 O;
    public m63 P;
    public final q8b Q;
    public boolean R;
    public byte S;
    public wob T;
    public bpb U;
    public cpb V;
    public cpb W;
    public int X;
    public final Handler Y;
    public final z94 Z;
    public final ey3 a0;
    public boolean b0;
    public boolean c0;
    public et4 d0;
    public long e0;
    public long f0;

    public tje(z94 z94Var, Looper looper) {
        super(3);
        Handler handler;
        q8b q8bVar = yob.D;
        this.Z = z94Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = lbf.a;
            handler = new Handler(looper, this);
        }
        this.Y = handler;
        this.Q = q8bVar;
        this.N = new fm5((byte) 17);
        this.O = new xb3(1, 0);
        this.a0 = new ey3((byte) 9, false);
        this.f0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
    }

    @Override
    public final void B(long r23, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tje.B(long, long):void");
    }

    @Override
    public final int G(et4 et4Var) {
        int i;
        boolean equals = Objects.equals(et4Var.t, "application/x-media3-cues");
        String str = et4Var.t;
        if (!equals) {
            q8b q8bVar = this.Q;
            q8bVar.getClass();
            if (!((yji) q8bVar.b).h(et4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                if (xn7.l(str)) {
                    return y69.b(1, 0, 0, 0);
                }
                return y69.b(0, 0, 0, 0);
            }
        }
        if (et4Var.X == 0) {
            i = 4;
        } else {
            i = 2;
        }
        return y69.b(i, 0, 0, 0);
    }

    public final void K() {
        boolean z;
        if (!Objects.equals(this.d0.t, "application/cea-608") && !Objects.equals(this.d0.t, "application/x-mp4-cea-608") && !Objects.equals(this.d0.t, "application/cea-708")) {
            z = false;
        } else {
            z = true;
        }
        String str = this.d0.t;
        if (z) {
            return;
        }
        rfe.b(q1i.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        yr4 yr4Var = fv5.b;
        l63 l63Var = new l63(N(this.e0), gj9.e);
        Handler handler = this.Y;
        if (handler != null) {
            handler.obtainMessage(1, l63Var).sendToTarget();
        } else {
            P(l63Var);
        }
    }

    public final long M() {
        if (this.X == -1) {
            return Long.MAX_VALUE;
        }
        this.V.getClass();
        if (this.X >= this.V.o0()) {
            return Long.MAX_VALUE;
        }
        return this.V.G(this.X);
    }

    public final long N(long j) {
        boolean z;
        if (j != -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        wyh.q(z);
        return j - this.w;
    }

    public final void O() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tje.O():void");
    }

    public final void P(l63 l63Var) {
        gj9 gj9Var = l63Var.a;
        z94 z94Var = this.Z;
        z94Var.a.m.e(27, new uu3(gj9Var, (byte) 16));
        fa4 fa4Var = z94Var.a;
        fa4Var.e0 = l63Var;
        fa4Var.m.e(27, new uu3(l63Var, (byte) 13));
    }

    public final void Q() {
        this.U = null;
        this.X = -1;
        cpb cpbVar = this.V;
        if (cpbVar != null) {
            cpbVar.release();
            this.V = null;
        }
        cpb cpbVar2 = this.W;
        if (cpbVar2 != null) {
            cpbVar2.release();
            this.W = null;
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((l63) message.obj);
            return true;
        }
        rfe.a();
        return false;
    }

    @Override
    public final String i() {
        return "TextRenderer";
    }

    @Override
    public final boolean l() {
        return this.c0;
    }

    @Override
    public final boolean m() {
        et4 et4Var = this.d0;
        if (et4Var != null) {
            if (Objects.equals(et4Var.t, "application/x-media3-cues")) {
                m63 m63Var = this.P;
                m63Var.getClass();
                if (m63Var.f(this.e0) == Long.MIN_VALUE) {
                    try {
                        y2a y2aVar = this.r;
                        y2aVar.getClass();
                        y2aVar.e();
                        return true;
                    } catch (IOException unused) {
                        return false;
                    }
                }
            } else if (!this.c0) {
                if (this.b0) {
                    cpb cpbVar = this.V;
                    long j = this.e0;
                    if (cpbVar == null || cpbVar.o0() <= 0 || cpbVar.G(cpbVar.o0() - 1) <= j) {
                        cpb cpbVar2 = this.W;
                        long j2 = this.e0;
                        if ((cpbVar2 == null || cpbVar2.o0() <= 0 || cpbVar2.G(cpbVar2.o0() - 1) <= j2) && this.U != null) {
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
    public final void p() {
        this.d0 = null;
        this.f0 = -9223372036854775807L;
        L();
        this.e0 = -9223372036854775807L;
        if (this.T != null) {
            Q();
            wob wobVar = this.T;
            wobVar.getClass();
            wobVar.release();
            this.T = null;
            this.S = (byte) 0;
        }
    }

    @Override
    public final void r(long j, boolean z, boolean z2) {
        this.e0 = j;
        m63 m63Var = this.P;
        if (m63Var != null) {
            m63Var.clear();
        }
        L();
        this.b0 = false;
        this.c0 = false;
        this.f0 = -9223372036854775807L;
        et4 et4Var = this.d0;
        if (et4Var != null && !Objects.equals(et4Var.t, "application/x-media3-cues")) {
            if (this.S != 0) {
                Q();
                wob wobVar = this.T;
                wobVar.getClass();
                wobVar.release();
                this.T = null;
                this.S = (byte) 0;
                O();
                return;
            }
            Q();
            wob wobVar2 = this.T;
            wobVar2.getClass();
            wobVar2.flush();
            wobVar2.a(this.x);
        }
    }

    @Override
    public final void y(et4[] et4VarArr, long j, long j2, h77 h77Var) {
        m63 h39Var;
        et4 et4Var = et4VarArr[0];
        this.d0 = et4Var;
        if (!Objects.equals(et4Var.t, "application/x-media3-cues")) {
            K();
            if (this.T != null) {
                this.S = (byte) 1;
                return;
            } else {
                O();
                return;
            }
        }
        if (this.d0.U == 1) {
            h39Var = new oa7();
        } else {
            h39Var = new h39();
        }
        this.P = h39Var;
    }
}
