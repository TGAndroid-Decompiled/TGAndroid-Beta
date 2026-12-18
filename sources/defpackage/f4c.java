package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;
public final class f4c extends qi0 implements Handler.Callback {
    public final c5g N;
    public final xd3 O;
    public m83 P;
    public final kf8 Q;
    public boolean R;
    public byte S;
    public pwb T;
    public uwb U;
    public vwb V;
    public vwb W;
    public int X;
    public final Handler Y;
    public final pc4 Z;
    public final bb4 a0;
    public boolean b0;
    public boolean c0;
    public ew4 d0;
    public long e0;
    public long f0;

    public f4c(pc4 pc4Var, Looper looper) {
        super(3);
        Handler handler;
        kf8 kf8Var = rwb.D;
        this.Z = pc4Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = ovc.a;
            handler = new Handler(looper, this);
        }
        this.Y = handler;
        this.Q = kf8Var;
        this.N = new c5g((byte) 16);
        this.O = new xd3(1, 0);
        this.a0 = new bb4((byte) 6, false);
        this.f0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
    }

    @Override
    public final void B(long r23, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f4c.B(long, long):void");
    }

    @Override
    public final int G(ew4 ew4Var) {
        int i;
        boolean equals = Objects.equals(ew4Var.t, "application/x-media3-cues");
        String str = ew4Var.t;
        if (!equals) {
            kf8 kf8Var = this.Q;
            kf8Var.getClass();
            if (!((jsf) kf8Var.b).s(ew4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                if (ns7.l(str)) {
                    return le9.c(1, 0, 0, 0);
                }
                return le9.c(0, 0, 0, 0);
            }
        }
        if (ew4Var.X == 0) {
            i = 4;
        } else {
            i = 2;
        }
        return le9.c(i, 0, 0, 0);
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
        wzb.b(jlf.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        xu4 xu4Var = uz5.b;
        l83 l83Var = new l83(N(this.e0), hp9.e);
        Handler handler = this.Y;
        if (handler != null) {
            handler.obtainMessage(1, l83Var).sendToTarget();
        } else {
            P(l83Var);
        }
    }

    public final long M() {
        if (this.X == -1) {
            return Long.MAX_VALUE;
        }
        this.V.getClass();
        if (this.X >= this.V.l()) {
            return Long.MAX_VALUE;
        }
        return this.V.d(this.X);
    }

    public final long N(long j) {
        boolean z;
        if (j != -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        nif.q(z);
        return j - this.w;
    }

    public final void O() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f4c.O():void");
    }

    public final void P(l83 l83Var) {
        hp9 hp9Var = l83Var.a;
        pc4 pc4Var = this.Z;
        pc4Var.a.m.e(27, new b04(hp9Var, (byte) 13));
        vc4 vc4Var = pc4Var.a;
        vc4Var.e0 = l83Var;
        vc4Var.m.e(27, new b04(l83Var, (byte) 10));
    }

    public final void Q() {
        this.U = null;
        this.X = -1;
        vwb vwbVar = this.V;
        if (vwbVar != null) {
            vwbVar.release();
            this.V = null;
        }
        vwb vwbVar2 = this.W;
        if (vwbVar2 != null) {
            vwbVar2.release();
            this.W = null;
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((l83) message.obj);
            return true;
        }
        wzb.a();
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
        ew4 ew4Var = this.d0;
        if (ew4Var != null) {
            if (Objects.equals(ew4Var.t, "application/x-media3-cues")) {
                m83 m83Var = this.P;
                m83Var.getClass();
                if (m83Var.a(this.e0) == Long.MIN_VALUE) {
                    try {
                        o9a o9aVar = this.r;
                        o9aVar.getClass();
                        o9aVar.g();
                        return true;
                    } catch (IOException unused) {
                        return false;
                    }
                }
            } else if (!this.c0) {
                if (this.b0) {
                    vwb vwbVar = this.V;
                    long j = this.e0;
                    if (vwbVar == null || vwbVar.l() <= 0 || vwbVar.d(vwbVar.l() - 1) <= j) {
                        vwb vwbVar2 = this.W;
                        long j2 = this.e0;
                        if ((vwbVar2 == null || vwbVar2.l() <= 0 || vwbVar2.d(vwbVar2.l() - 1) <= j2) && this.U != null) {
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
            pwb pwbVar = this.T;
            pwbVar.getClass();
            pwbVar.release();
            this.T = null;
            this.S = (byte) 0;
        }
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        this.e0 = j;
        m83 m83Var = this.P;
        if (m83Var != null) {
            m83Var.clear();
        }
        L();
        this.b0 = false;
        this.c0 = false;
        this.f0 = -9223372036854775807L;
        ew4 ew4Var = this.d0;
        if (ew4Var != null && !Objects.equals(ew4Var.t, "application/x-media3-cues")) {
            if (this.S != 0) {
                Q();
                pwb pwbVar = this.T;
                pwbVar.getClass();
                pwbVar.release();
                this.T = null;
                this.S = (byte) 0;
                O();
                return;
            }
            Q();
            pwb pwbVar2 = this.T;
            pwbVar2.getClass();
            pwbVar2.flush();
            pwbVar2.a(this.x);
        }
    }

    @Override
    public final void y(ew4[] ew4VarArr, long j, long j2, sb7 sb7Var) {
        m83 l49Var;
        ew4 ew4Var = ew4VarArr[0];
        this.d0 = ew4Var;
        if (!Objects.equals(ew4Var.t, "application/x-media3-cues")) {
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
            l49Var = new cf7();
        } else {
            l49Var = new l49((byte) 1);
        }
        this.P = l49Var;
    }
}
