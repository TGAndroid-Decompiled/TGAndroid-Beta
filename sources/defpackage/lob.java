package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;
public final class lob extends vg0 implements Handler.Callback {
    public final w6f K;
    public final ba3 L;
    public x43 M;
    public final gh9 N;
    public boolean O;
    public byte P;
    public zgb Q;
    public ehb R;
    public fhb S;
    public fhb T;
    public int U;
    public final Handler V;
    public final w64 W;
    public final vn4 X;
    public boolean Y;
    public boolean Z;
    public ip4 a0;
    public long b0;
    public long c0;

    public lob(w64 w64Var, Looper looper) {
        super(3);
        Handler handler;
        gh9 gh9Var = bhb.A;
        this.W = w64Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = xec.a;
            handler = new Handler(looper, this);
        }
        this.V = handler;
        this.N = gh9Var;
        this.K = new w6f((byte) 16);
        this.L = new ba3(1, 0);
        this.X = new vn4((byte) 1, false);
        this.c0 = -9223372036854775807L;
        this.b0 = -9223372036854775807L;
    }

    @Override
    public final void B(long r23, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lob.B(long, long):void");
    }

    @Override
    public final int G(ip4 ip4Var) {
        int i;
        boolean equals = Objects.equals(ip4Var.t, "application/x-media3-cues");
        String str = ip4Var.t;
        if (!equals) {
            gh9 gh9Var = this.N;
            gh9Var.getClass();
            if (!((rlf) gh9Var.b).j(ip4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                if (lh7.l(str)) {
                    return uv6.a(1, 0, 0, 0);
                }
                return uv6.a(0, 0, 0, 0);
            }
        }
        if (ip4Var.X == 0) {
            i = 4;
        } else {
            i = 2;
        }
        return uv6.a(i, 0, 0, 0);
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
        wtb.i(d2f.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        mp5 mp5Var = op5.b;
        w43 w43Var = new w43(N(this.b0), rb9.e);
        Handler handler = this.V;
        if (handler != null) {
            handler.obtainMessage(1, w43Var).sendToTarget();
        } else {
            P(w43Var);
        }
    }

    public final long M() {
        if (this.U == -1) {
            return Long.MAX_VALUE;
        }
        this.S.getClass();
        if (this.U >= this.S.q()) {
            return Long.MAX_VALUE;
        }
        return this.S.i(this.U);
    }

    public final long N(long j) {
        boolean z;
        if (j != -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        yye.p(z);
        return j - this.w;
    }

    public final void O() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lob.O():void");
    }

    public final void P(w43 w43Var) {
        rb9 rb9Var = w43Var.a;
        w64 w64Var = this.W;
        w64Var.a.m.e(27, new ou3(rb9Var, (byte) 14));
        b74 b74Var = w64Var.a;
        b74Var.e0 = w43Var;
        b74Var.m.e(27, new ou3(w43Var, (byte) 11));
    }

    public final void Q() {
        this.R = null;
        this.U = -1;
        fhb fhbVar = this.S;
        if (fhbVar != null) {
            fhbVar.release();
            this.S = null;
        }
        fhb fhbVar2 = this.T;
        if (fhbVar2 != null) {
            fhbVar2.release();
            this.T = null;
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((w43) message.obj);
            return true;
        }
        wtb.g();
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
        ip4 ip4Var = this.a0;
        if (ip4Var != null) {
            if (Objects.equals(ip4Var.t, "application/x-media3-cues")) {
                x43 x43Var = this.M;
                x43Var.getClass();
                if (x43Var.a(this.b0) == Long.MIN_VALUE) {
                    try {
                        jv9 jv9Var = this.r;
                        jv9Var.getClass();
                        jv9Var.g();
                        return true;
                    } catch (IOException unused) {
                        return false;
                    }
                }
            } else if (!this.Z) {
                if (this.Y) {
                    fhb fhbVar = this.S;
                    long j = this.b0;
                    if (fhbVar == null || fhbVar.q() <= 0 || fhbVar.i(fhbVar.q() - 1) <= j) {
                        fhb fhbVar2 = this.T;
                        long j2 = this.b0;
                        if ((fhbVar2 == null || fhbVar2.q() <= 0 || fhbVar2.i(fhbVar2.q() - 1) <= j2) && this.R != null) {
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
            zgb zgbVar = this.Q;
            zgbVar.getClass();
            zgbVar.release();
            this.Q = null;
            this.P = (byte) 0;
        }
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        this.b0 = j;
        x43 x43Var = this.M;
        if (x43Var != null) {
            x43Var.clear();
        }
        L();
        this.Y = false;
        this.Z = false;
        this.c0 = -9223372036854775807L;
        ip4 ip4Var = this.a0;
        if (ip4Var != null && !Objects.equals(ip4Var.t, "application/x-media3-cues")) {
            if (this.P != 0) {
                Q();
                zgb zgbVar = this.Q;
                zgbVar.getClass();
                zgbVar.release();
                this.Q = null;
                this.P = (byte) 0;
                O();
                return;
            }
            Q();
            zgb zgbVar2 = this.Q;
            zgbVar2.getClass();
            zgbVar2.flush();
            zgbVar2.a(this.x);
        }
    }

    @Override
    public final void y(ip4[] ip4VarArr, long j, long j2, z07 z07Var) {
        x43 yh2Var;
        ip4 ip4Var = ip4VarArr[0];
        this.a0 = ip4Var;
        if (!Objects.equals(ip4Var.t, "application/x-media3-cues")) {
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
            yh2Var = new i47();
        } else {
            yh2Var = new yh2((byte) 2);
        }
        this.M = yh2Var;
    }
}
