package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;
public final class lpd extends nj0 implements Handler.Callback {
    public final vqh N;
    public final te3 O;
    public h93 P;
    public final g9a Q;
    public boolean R;
    public byte S;
    public kyb T;
    public pyb U;
    public qyb V;
    public qyb W;
    public int X;
    public final Handler Y;
    public final nd4 Z;
    public final ti4 a0;
    public boolean b0;
    public boolean c0;
    public cx4 d0;
    public long e0;
    public long f0;

    public lpd(nd4 nd4Var, Looper looper) {
        super(3);
        Handler handler;
        g9a g9aVar = myb.D;
        this.Z = nd4Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = ghe.a;
            handler = new Handler(looper, this);
        }
        this.Y = handler;
        this.Q = g9aVar;
        this.N = new vqh((byte) 16);
        this.O = new te3(1, 0);
        this.a0 = new ti4((byte) 5, false);
        this.f0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
    }

    @Override
    public final void B(long r23, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lpd.B(long, long):void");
    }

    @Override
    public final int G(cx4 cx4Var) {
        int i;
        boolean equals = Objects.equals(cx4Var.t, "application/x-media3-cues");
        String str = cx4Var.t;
        if (!equals) {
            g9a g9aVar = this.Q;
            g9aVar.getClass();
            if (!((ceh) g9aVar.b).t(cx4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                if (vt7.l(str)) {
                    return de9.b(1, 0, 0, 0);
                }
                return de9.b(0, 0, 0, 0);
            }
        }
        if (cx4Var.X == 0) {
            i = 4;
        } else {
            i = 2;
        }
        return de9.b(i, 0, 0, 0);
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
        dld.b(h7h.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        vv4 vv4Var = t06.b;
        g93 g93Var = new g93(N(this.e0), tq9.e);
        Handler handler = this.Y;
        if (handler != null) {
            handler.obtainMessage(1, g93Var).sendToTarget();
        } else {
            P(g93Var);
        }
    }

    public final long M() {
        if (this.X == -1) {
            return Long.MAX_VALUE;
        }
        this.V.getClass();
        if (this.X >= this.V.Q()) {
            return Long.MAX_VALUE;
        }
        return this.V.u(this.X);
    }

    public final long N(long j) {
        boolean z;
        if (j != -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        i4h.q(z);
        return j - this.w;
    }

    public final void O() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lpd.O():void");
    }

    public final void P(g93 g93Var) {
        tq9 tq9Var = g93Var.a;
        nd4 nd4Var = this.Z;
        nd4Var.a.m.e(27, new ux3(tq9Var, (byte) 16));
        td4 td4Var = nd4Var.a;
        td4Var.e0 = g93Var;
        td4Var.m.e(27, new ux3(g93Var, (byte) 13));
    }

    public final void Q() {
        this.U = null;
        this.X = -1;
        qyb qybVar = this.V;
        if (qybVar != null) {
            qybVar.release();
            this.V = null;
        }
        qyb qybVar2 = this.W;
        if (qybVar2 != null) {
            qybVar2.release();
            this.W = null;
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((g93) message.obj);
            return true;
        }
        dld.a();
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
        cx4 cx4Var = this.d0;
        if (cx4Var != null) {
            if (Objects.equals(cx4Var.t, "application/x-media3-cues")) {
                h93 h93Var = this.P;
                h93Var.getClass();
                if (h93Var.a(this.e0) == Long.MIN_VALUE) {
                    try {
                        uaa uaaVar = this.r;
                        uaaVar.getClass();
                        uaaVar.b();
                        return true;
                    } catch (IOException unused) {
                        return false;
                    }
                }
            } else if (!this.c0) {
                if (this.b0) {
                    qyb qybVar = this.V;
                    long j = this.e0;
                    if (qybVar == null || qybVar.Q() <= 0 || qybVar.u(qybVar.Q() - 1) <= j) {
                        qyb qybVar2 = this.W;
                        long j2 = this.e0;
                        if ((qybVar2 == null || qybVar2.Q() <= 0 || qybVar2.u(qybVar2.Q() - 1) <= j2) && this.U != null) {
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
            kyb kybVar = this.T;
            kybVar.getClass();
            kybVar.release();
            this.T = null;
            this.S = (byte) 0;
        }
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        this.e0 = j;
        h93 h93Var = this.P;
        if (h93Var != null) {
            h93Var.clear();
        }
        L();
        this.b0 = false;
        this.c0 = false;
        this.f0 = -9223372036854775807L;
        cx4 cx4Var = this.d0;
        if (cx4Var != null && !Objects.equals(cx4Var.t, "application/x-media3-cues")) {
            if (this.S != 0) {
                Q();
                kyb kybVar = this.T;
                kybVar.getClass();
                kybVar.release();
                this.T = null;
                this.S = (byte) 0;
                O();
                return;
            }
            Q();
            kyb kybVar2 = this.T;
            kybVar2.getClass();
            kybVar2.flush();
            kybVar2.a(this.x);
        }
    }

    @Override
    public final void y(cx4[] cx4VarArr, long j, long j2, xc7 xc7Var) {
        h93 ys4Var;
        cx4 cx4Var = cx4VarArr[0];
        this.d0 = cx4Var;
        if (!Objects.equals(cx4Var.t, "application/x-media3-cues")) {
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
            ys4Var = new gg7();
        } else {
            ys4Var = new ys4((byte) 2);
        }
        this.P = ys4Var;
    }
}
