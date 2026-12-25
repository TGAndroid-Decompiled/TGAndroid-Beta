package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;
public final class a5c extends qj0 implements Handler.Callback {
    public final f6g N;
    public final ze3 O;
    public o93 P;
    public final ef9 Q;
    public boolean R;
    public byte S;
    public lxb T;
    public qxb U;
    public rxb V;
    public rxb W;
    public int X;
    public final Handler Y;
    public final sd4 Z;
    public final yi4 a0;
    public boolean b0;
    public boolean c0;
    public gx4 d0;
    public long e0;
    public long f0;

    public a5c(sd4 sd4Var, Looper looper) {
        super(3);
        Handler handler;
        ef9 ef9Var = nxb.D;
        this.Z = sd4Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = swc.a;
            handler = new Handler(looper, this);
        }
        this.Y = handler;
        this.Q = ef9Var;
        this.N = new f6g((byte) 16);
        this.O = new ze3(1, 0);
        this.a0 = new yi4((byte) 5, false);
        this.f0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
    }

    @Override
    public final void B(long r23, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a5c.B(long, long):void");
    }

    @Override
    public final int G(gx4 gx4Var) {
        int i;
        boolean equals = Objects.equals(gx4Var.t, "application/x-media3-cues");
        String str = gx4Var.t;
        if (!equals) {
            ef9 ef9Var = this.Q;
            ef9Var.getClass();
            if (!((ntf) ef9Var.b).t(gx4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                if (lt7.l(str)) {
                    return hd9.b(1, 0, 0, 0);
                }
                return hd9.b(0, 0, 0, 0);
            }
        }
        if (gx4Var.X == 0) {
            i = 4;
        } else {
            i = 2;
        }
        return hd9.b(i, 0, 0, 0);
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
        qac.g(omf.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        zv4 zv4Var = x06.b;
        n93 n93Var = new n93(N(this.e0), zp9.e);
        Handler handler = this.Y;
        if (handler != null) {
            handler.obtainMessage(1, n93Var).sendToTarget();
        } else {
            P(n93Var);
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
        tjf.q(z);
        return j - this.w;
    }

    public final void O() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a5c.O():void");
    }

    public final void P(n93 n93Var) {
        zp9 zp9Var = n93Var.a;
        sd4 sd4Var = this.Z;
        sd4Var.a.m.e(27, new yx3(zp9Var, (byte) 16));
        yd4 yd4Var = sd4Var.a;
        yd4Var.e0 = n93Var;
        yd4Var.m.e(27, new yx3(n93Var, (byte) 13));
    }

    public final void Q() {
        this.U = null;
        this.X = -1;
        rxb rxbVar = this.V;
        if (rxbVar != null) {
            rxbVar.release();
            this.V = null;
        }
        rxb rxbVar2 = this.W;
        if (rxbVar2 != null) {
            rxbVar2.release();
            this.W = null;
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((n93) message.obj);
            return true;
        }
        qac.e();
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
        gx4 gx4Var = this.d0;
        if (gx4Var != null) {
            if (Objects.equals(gx4Var.t, "application/x-media3-cues")) {
                o93 o93Var = this.P;
                o93Var.getClass();
                if (o93Var.a(this.e0) == Long.MIN_VALUE) {
                    try {
                        caa caaVar = this.r;
                        caaVar.getClass();
                        caaVar.g();
                        return true;
                    } catch (IOException unused) {
                        return false;
                    }
                }
            } else if (!this.c0) {
                if (this.b0) {
                    rxb rxbVar = this.V;
                    long j = this.e0;
                    if (rxbVar == null || rxbVar.q() <= 0 || rxbVar.j(rxbVar.q() - 1) <= j) {
                        rxb rxbVar2 = this.W;
                        long j2 = this.e0;
                        if ((rxbVar2 == null || rxbVar2.q() <= 0 || rxbVar2.j(rxbVar2.q() - 1) <= j2) && this.U != null) {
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
            lxb lxbVar = this.T;
            lxbVar.getClass();
            lxbVar.release();
            this.T = null;
            this.S = (byte) 0;
        }
    }

    @Override
    public final void r(long j, boolean z, boolean z2) {
        this.e0 = j;
        o93 o93Var = this.P;
        if (o93Var != null) {
            o93Var.clear();
        }
        L();
        this.b0 = false;
        this.c0 = false;
        this.f0 = -9223372036854775807L;
        gx4 gx4Var = this.d0;
        if (gx4Var != null && !Objects.equals(gx4Var.t, "application/x-media3-cues")) {
            if (this.S != 0) {
                Q();
                lxb lxbVar = this.T;
                lxbVar.getClass();
                lxbVar.release();
                this.T = null;
                this.S = (byte) 0;
                O();
                return;
            }
            Q();
            lxb lxbVar2 = this.T;
            lxbVar2.getClass();
            lxbVar2.flush();
            lxbVar2.a(this.x);
        }
    }

    @Override
    public final void y(gx4[] gx4VarArr, long j, long j2, qc7 qc7Var) {
        o93 x87Var;
        gx4 gx4Var = gx4VarArr[0];
        this.d0 = gx4Var;
        if (!Objects.equals(gx4Var.t, "application/x-media3-cues")) {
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
            x87Var = new ag7();
        } else {
            x87Var = new x87((byte) 1);
        }
        this.P = x87Var;
    }
}
