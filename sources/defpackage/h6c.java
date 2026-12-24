package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;
public final class h6c extends qj0 implements Handler.Callback {
    public final o7g N;
    public final bf3 O;
    public q93 P;
    public final eg9 Q;
    public boolean R;
    public byte S;
    public qyb T;
    public vyb U;
    public wyb V;
    public wyb W;
    public int X;
    public final Handler Y;
    public final ud4 Z;
    public final aj4 a0;
    public boolean b0;
    public boolean c0;
    public ix4 d0;
    public long e0;
    public long f0;

    public h6c(ud4 ud4Var, Looper looper) {
        super(3);
        Handler handler;
        eg9 eg9Var = syb.D;
        this.Z = ud4Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = ayc.a;
            handler = new Handler(looper, this);
        }
        this.Y = handler;
        this.Q = eg9Var;
        this.N = new o7g((byte) 16);
        this.O = new bf3(1, 0);
        this.a0 = new aj4((byte) 5, false);
        this.f0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
    }

    @Override
    public final void B(long r23, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h6c.B(long, long):void");
    }

    @Override
    public final int G(ix4 ix4Var) {
        int i;
        boolean equals = Objects.equals(ix4Var.t, "application/x-media3-cues");
        String str = ix4Var.t;
        if (!equals) {
            eg9 eg9Var = this.Q;
            eg9Var.getClass();
            if (!((wuf) eg9Var.b).t(ix4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                if (zt7.l(str)) {
                    return dg9.b(1, 0, 0, 0);
                }
                return dg9.b(0, 0, 0, 0);
            }
        }
        if (ix4Var.X == 0) {
            i = 4;
        } else {
            i = 2;
        }
        return dg9.b(i, 0, 0, 0);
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
        w5c.h(wnf.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        bw4 bw4Var = b16.b;
        p93 p93Var = new p93(N(this.e0), zq9.e);
        Handler handler = this.Y;
        if (handler != null) {
            handler.obtainMessage(1, p93Var).sendToTarget();
        } else {
            P(p93Var);
        }
    }

    public final long M() {
        if (this.X == -1) {
            return Long.MAX_VALUE;
        }
        this.V.getClass();
        if (this.X >= this.V.q()) {
            return Long.MAX_VALUE;
        }
        return this.V.j(this.X);
    }

    public final long N(long j) {
        boolean z;
        if (j != -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        alf.q(z);
        return j - this.w;
    }

    public final void O() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h6c.O():void");
    }

    public final void P(p93 p93Var) {
        zq9 zq9Var = p93Var.a;
        ud4 ud4Var = this.Z;
        ud4Var.a.m.e(27, new ay3(zq9Var, (byte) 16));
        ae4 ae4Var = ud4Var.a;
        ae4Var.e0 = p93Var;
        ae4Var.m.e(27, new ay3(p93Var, (byte) 13));
    }

    public final void Q() {
        this.U = null;
        this.X = -1;
        wyb wybVar = this.V;
        if (wybVar != null) {
            wybVar.release();
            this.V = null;
        }
        wyb wybVar2 = this.W;
        if (wybVar2 != null) {
            wybVar2.release();
            this.W = null;
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((p93) message.obj);
            return true;
        }
        w5c.e();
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
        ix4 ix4Var = this.d0;
        if (ix4Var != null) {
            if (Objects.equals(ix4Var.t, "application/x-media3-cues")) {
                q93 q93Var = this.P;
                q93Var.getClass();
                if (q93Var.a(this.e0) == Long.MIN_VALUE) {
                    try {
                        cba cbaVar = this.r;
                        cbaVar.getClass();
                        cbaVar.g();
                        return true;
                    } catch (IOException unused) {
                        return false;
                    }
                }
            } else if (!this.c0) {
                if (this.b0) {
                    wyb wybVar = this.V;
                    long j = this.e0;
                    if (wybVar == null || wybVar.q() <= 0 || wybVar.j(wybVar.q() - 1) <= j) {
                        wyb wybVar2 = this.W;
                        long j2 = this.e0;
                        if ((wybVar2 == null || wybVar2.q() <= 0 || wybVar2.j(wybVar2.q() - 1) <= j2) && this.U != null) {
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
            qyb qybVar = this.T;
            qybVar.getClass();
            qybVar.release();
            this.T = null;
            this.S = (byte) 0;
        }
    }

    @Override
    public final void r(long j, boolean z, boolean z2) {
        this.e0 = j;
        q93 q93Var = this.P;
        if (q93Var != null) {
            q93Var.clear();
        }
        L();
        this.b0 = false;
        this.c0 = false;
        this.f0 = -9223372036854775807L;
        ix4 ix4Var = this.d0;
        if (ix4Var != null && !Objects.equals(ix4Var.t, "application/x-media3-cues")) {
            if (this.S != 0) {
                Q();
                qyb qybVar = this.T;
                qybVar.getClass();
                qybVar.release();
                this.T = null;
                this.S = (byte) 0;
                O();
                return;
            }
            Q();
            qyb qybVar2 = this.T;
            qybVar2.getClass();
            qybVar2.flush();
            qybVar2.a(this.x);
        }
    }

    @Override
    public final void y(ix4[] ix4VarArr, long j, long j2, fd7 fd7Var) {
        q93 m97Var;
        ix4 ix4Var = ix4VarArr[0];
        this.d0 = ix4Var;
        if (!Objects.equals(ix4Var.t, "application/x-media3-cues")) {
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
            m97Var = new pg7();
        } else {
            m97Var = new m97((byte) 1);
        }
        this.P = m97Var;
    }
}
