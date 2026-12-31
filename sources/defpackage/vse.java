package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;
public final class vse extends oi0 implements Handler.Callback {
    public final bj5 N;
    public final ia3 O;
    public x43 P;
    public final w6b Q;
    public boolean R;
    public byte S;
    public lhb T;
    public qhb U;
    public rhb V;
    public rhb W;
    public int X;
    public final Handler Y;
    public final y74 Z;
    public final oj3 a0;
    public boolean b0;
    public boolean c0;
    public qq4 d0;
    public long e0;
    public long f0;

    public vse(y74 y74Var, Looper looper) {
        super(3);
        Handler handler;
        w6b w6bVar = nhb.D;
        this.Z = y74Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = pjf.a;
            handler = new Handler(looper, this);
        }
        this.Y = handler;
        this.Q = w6bVar;
        this.N = new bj5((byte) 17);
        this.O = new ia3(1, 0);
        this.a0 = new oj3((byte) 11, false);
        this.f0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
    }

    @Override
    public final void B(long r23, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vse.B(long, long):void");
    }

    @Override
    public final int G(qq4 qq4Var) {
        int i;
        boolean equals = Objects.equals(qq4Var.t, "application/x-media3-cues");
        String str = qq4Var.t;
        if (!equals) {
            w6b w6bVar = this.Q;
            w6bVar.getClass();
            if (!((jri) w6bVar.b).l(qq4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                if (rj7.l(str)) {
                    return dd8.b(1, 0, 0, 0);
                }
                return dd8.b(0, 0, 0, 0);
            }
        }
        if (qq4Var.X == 0) {
            i = 4;
        } else {
            i = 2;
        }
        return dd8.b(i, 0, 0, 0);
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
        une.b(pai.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        mp4 mp4Var = vr5.b;
        w43 w43Var = new w43(N(this.e0), wd9.e);
        Handler handler = this.Y;
        if (handler != null) {
            handler.obtainMessage(1, w43Var).sendToTarget();
        } else {
            P(w43Var);
        }
    }

    public final long M() {
        if (this.X == -1) {
            return Long.MAX_VALUE;
        }
        this.V.getClass();
        if (this.X >= this.V.y0()) {
            return Long.MAX_VALUE;
        }
        return this.V.F(this.X);
    }

    public final long N(long j) {
        boolean z;
        if (j != -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        a7i.q(z);
        return j - this.w;
    }

    public final void O() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vse.O():void");
    }

    public final void P(w43 w43Var) {
        wd9 wd9Var = w43Var.a;
        y74 y74Var = this.Z;
        y74Var.a.m.e(27, new et3(wd9Var, (byte) 16));
        e84 e84Var = y74Var.a;
        e84Var.e0 = w43Var;
        e84Var.m.e(27, new et3(w43Var, (byte) 13));
    }

    public final void Q() {
        this.U = null;
        this.X = -1;
        rhb rhbVar = this.V;
        if (rhbVar != null) {
            rhbVar.release();
            this.V = null;
        }
        rhb rhbVar2 = this.W;
        if (rhbVar2 != null) {
            rhbVar2.release();
            this.W = null;
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((w43) message.obj);
            return true;
        }
        une.a();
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
        qq4 qq4Var = this.d0;
        if (qq4Var != null) {
            if (Objects.equals(qq4Var.t, "application/x-media3-cues")) {
                x43 x43Var = this.P;
                x43Var.getClass();
                if (x43Var.e(this.e0) == Long.MIN_VALUE) {
                    try {
                        ax9 ax9Var = this.r;
                        ax9Var.getClass();
                        ax9Var.c();
                        return true;
                    } catch (IOException unused) {
                        return false;
                    }
                }
            } else if (!this.c0) {
                if (this.b0) {
                    rhb rhbVar = this.V;
                    long j = this.e0;
                    if (rhbVar == null || rhbVar.y0() <= 0 || rhbVar.F(rhbVar.y0() - 1) <= j) {
                        rhb rhbVar2 = this.W;
                        long j2 = this.e0;
                        if ((rhbVar2 == null || rhbVar2.y0() <= 0 || rhbVar2.F(rhbVar2.y0() - 1) <= j2) && this.U != null) {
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
    public final void o() {
        this.d0 = null;
        this.f0 = -9223372036854775807L;
        L();
        this.e0 = -9223372036854775807L;
        if (this.T != null) {
            Q();
            lhb lhbVar = this.T;
            lhbVar.getClass();
            lhbVar.release();
            this.T = null;
            this.S = (byte) 0;
        }
    }

    @Override
    public final void r(long j, boolean z, boolean z2) {
        this.e0 = j;
        x43 x43Var = this.P;
        if (x43Var != null) {
            x43Var.clear();
        }
        L();
        this.b0 = false;
        this.c0 = false;
        this.f0 = -9223372036854775807L;
        qq4 qq4Var = this.d0;
        if (qq4Var != null && !Objects.equals(qq4Var.t, "application/x-media3-cues")) {
            if (this.S != 0) {
                Q();
                lhb lhbVar = this.T;
                lhbVar.getClass();
                lhbVar.release();
                this.T = null;
                this.S = (byte) 0;
                O();
                return;
            }
            Q();
            lhb lhbVar2 = this.T;
            lhbVar2.getClass();
            lhbVar2.flush();
            lhbVar2.a(this.x);
        }
    }

    @Override
    public final void y(qq4[] qq4VarArr, long j, long j2, k37 k37Var) {
        x43 m59Var;
        qq4 qq4Var = qq4VarArr[0];
        this.d0 = qq4Var;
        if (!Objects.equals(qq4Var.t, "application/x-media3-cues")) {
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
            m59Var = new o67();
        } else {
            m59Var = new m59((byte) 3);
        }
        this.P = m59Var;
    }
}
