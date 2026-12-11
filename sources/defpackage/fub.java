package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;
public final class fub extends ei0 implements Handler.Callback {
    public final wcf K;
    public final zb3 L;
    public v63 M;
    public final q79 N;
    public boolean O;
    public byte P;
    public smb Q;
    public xmb R;
    public ymb S;
    public ymb T;
    public int U;
    public final Handler V;
    public final v84 W;
    public final bq4 X;
    public boolean Y;
    public boolean Z;
    public sr4 a0;
    public long b0;
    public long c0;

    public fub(v84 v84Var, Looper looper) {
        super(3);
        Handler handler;
        q79 q79Var = umb.A;
        this.W = v84Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = nkc.a;
            handler = new Handler(looper, this);
        }
        this.V = handler;
        this.N = q79Var;
        this.K = new wcf((byte) 16);
        this.L = new zb3(1, 0);
        this.X = new bq4((byte) 2);
        this.c0 = -9223372036854775807L;
        this.b0 = -9223372036854775807L;
    }

    @Override
    public final void B(long r23, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fub.B(long, long):void");
    }

    @Override
    public final int G(sr4 sr4Var) {
        int i;
        boolean equals = Objects.equals(sr4Var.t, "application/x-media3-cues");
        String str = sr4Var.t;
        if (!equals) {
            q79 q79Var = this.N;
            q79Var.getClass();
            if (!((rrf) q79Var.b).j(sr4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                if (tl7.l(str)) {
                    return xz6.a(1, 0, 0, 0);
                }
                return xz6.a(0, 0, 0, 0);
            }
        }
        if (sr4Var.X == 0) {
            i = 4;
        } else {
            i = 2;
        }
        return xz6.a(i, 0, 0, 0);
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
        xpb.d(k8f.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        zt5 zt5Var = bu5.b;
        u63 u63Var = new u63(N(this.b0), dh9.e);
        Handler handler = this.V;
        if (handler != null) {
            handler.obtainMessage(1, u63Var).sendToTarget();
        } else {
            P(u63Var);
        }
    }

    public final long M() {
        if (this.U == -1) {
            return Long.MAX_VALUE;
        }
        this.S.getClass();
        if (this.U >= this.S.s()) {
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
        g5f.p(z);
        return j - this.w;
    }

    public final void O() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fub.O():void");
    }

    public final void P(u63 u63Var) {
        dh9 dh9Var = u63Var.a;
        v84 v84Var = this.W;
        v84Var.a.m.e(27, new lw3(dh9Var, (byte) 15));
        a94 a94Var = v84Var.a;
        a94Var.e0 = u63Var;
        a94Var.m.e(27, new lw3(u63Var, (byte) 12));
    }

    public final void Q() {
        this.R = null;
        this.U = -1;
        ymb ymbVar = this.S;
        if (ymbVar != null) {
            ymbVar.release();
            this.S = null;
        }
        ymb ymbVar2 = this.T;
        if (ymbVar2 != null) {
            ymbVar2.release();
            this.T = null;
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((u63) message.obj);
            return true;
        }
        xpb.b();
        return false;
    }

    @Override
    public final String i() {
        return "TextRenderer";
    }

    @Override
    public final boolean n() {
        return this.Z;
    }

    @Override
    public final boolean o() {
        sr4 sr4Var = this.a0;
        if (sr4Var != null) {
            if (Objects.equals(sr4Var.t, "application/x-media3-cues")) {
                v63 v63Var = this.M;
                v63Var.getClass();
                if (v63Var.a(this.b0) == Long.MIN_VALUE) {
                    try {
                        o0a o0aVar = this.r;
                        o0aVar.getClass();
                        o0aVar.f();
                        return true;
                    } catch (IOException unused) {
                        return false;
                    }
                }
            } else if (!this.Z) {
                if (this.Y) {
                    ymb ymbVar = this.S;
                    long j = this.b0;
                    if (ymbVar == null || ymbVar.s() <= 0 || ymbVar.i(ymbVar.s() - 1) <= j) {
                        ymb ymbVar2 = this.T;
                        long j2 = this.b0;
                        if ((ymbVar2 == null || ymbVar2.s() <= 0 || ymbVar2.i(ymbVar2.s() - 1) <= j2) && this.R != null) {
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
            smb smbVar = this.Q;
            smbVar.getClass();
            smbVar.release();
            this.Q = null;
            this.P = (byte) 0;
        }
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        this.b0 = j;
        v63 v63Var = this.M;
        if (v63Var != null) {
            v63Var.clear();
        }
        L();
        this.Y = false;
        this.Z = false;
        this.c0 = -9223372036854775807L;
        sr4 sr4Var = this.a0;
        if (sr4Var != null && !Objects.equals(sr4Var.t, "application/x-media3-cues")) {
            if (this.P != 0) {
                Q();
                smb smbVar = this.Q;
                smbVar.getClass();
                smbVar.release();
                this.Q = null;
                this.P = (byte) 0;
                O();
                return;
            }
            Q();
            smb smbVar2 = this.Q;
            smbVar2.getClass();
            smbVar2.flush();
            smbVar2.a(this.x);
        }
    }

    @Override
    public final void y(sr4[] sr4VarArr, long j, long j2, b57 b57Var) {
        v63 xp7Var;
        sr4 sr4Var = sr4VarArr[0];
        this.a0 = sr4Var;
        if (!Objects.equals(sr4Var.t, "application/x-media3-cues")) {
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
            xp7Var = new l87();
        } else {
            xp7Var = new xp7((byte) 2);
        }
        this.M = xp7Var;
    }
}
