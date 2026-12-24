package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;
public final class lyb extends ei0 implements Handler.Callback {
    public final lif K;
    public final ic3 L;
    public e73 M;
    public final wh8 N;
    public boolean O;
    public byte P;
    public wqb Q;
    public brb R;
    public crb S;
    public crb T;
    public int U;
    public final Handler V;
    public final j94 W;
    public final fn4 X;
    public boolean Y;
    public boolean Z;
    public is4 a0;
    public long b0;
    public long c0;

    public lyb(j94 j94Var, Looper looper) {
        super(3);
        Handler handler;
        wh8 wh8Var = yqb.A;
        this.W = j94Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = spc.a;
            handler = new Handler(looper, this);
        }
        this.V = handler;
        this.N = wh8Var;
        this.K = new lif((byte) 16);
        this.L = new ic3(1, 0);
        this.X = new fn4((byte) 3, false);
        this.c0 = -9223372036854775807L;
        this.b0 = -9223372036854775807L;
    }

    @Override
    public final void B(long r23, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lyb.B(long, long):void");
    }

    @Override
    public final int G(is4 is4Var) {
        int i;
        boolean equals = Objects.equals(is4Var.t, "application/x-media3-cues");
        String str = is4Var.t;
        if (!equals) {
            wh8 wh8Var = this.N;
            wh8Var.getClass();
            if (!((gxf) wh8Var.b).g(is4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                if (yn7.l(str)) {
                    return j47.a(1, 0, 0, 0);
                }
                return j47.a(0, 0, 0, 0);
            }
        }
        if (is4Var.X == 0) {
            i = 4;
        } else {
            i = 2;
        }
        return j47.a(i, 0, 0, 0);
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
        cub.b(zdf.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        jv5 jv5Var = lv5.b;
        d73 d73Var = new d73(N(this.b0), gk9.e);
        Handler handler = this.V;
        if (handler != null) {
            handler.obtainMessage(1, d73Var).sendToTarget();
        } else {
            P(d73Var);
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
        return this.S.e(this.U);
    }

    public final long N(long j) {
        boolean z;
        if (j != -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        vaf.p(z);
        return j - this.w;
    }

    public final void O() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lyb.O():void");
    }

    public final void P(d73 d73Var) {
        gk9 gk9Var = d73Var.a;
        j94 j94Var = this.W;
        j94Var.a.m.e(27, new dx3(gk9Var, (byte) 15));
        o94 o94Var = j94Var.a;
        o94Var.e0 = d73Var;
        o94Var.m.e(27, new dx3(d73Var, (byte) 12));
    }

    public final void Q() {
        this.R = null;
        this.U = -1;
        crb crbVar = this.S;
        if (crbVar != null) {
            crbVar.release();
            this.S = null;
        }
        crb crbVar2 = this.T;
        if (crbVar2 != null) {
            crbVar2.release();
            this.T = null;
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((d73) message.obj);
            return true;
        }
        cub.a();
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
        is4 is4Var = this.a0;
        if (is4Var != null) {
            if (Objects.equals(is4Var.t, "application/x-media3-cues")) {
                e73 e73Var = this.M;
                e73Var.getClass();
                if (e73Var.a(this.b0) == Long.MIN_VALUE) {
                    try {
                        t3a t3aVar = this.r;
                        t3aVar.getClass();
                        t3aVar.f();
                        return true;
                    } catch (IOException unused) {
                        return false;
                    }
                }
            } else if (!this.Z) {
                if (this.Y) {
                    crb crbVar = this.S;
                    long j = this.b0;
                    if (crbVar == null || crbVar.g() <= 0 || crbVar.e(crbVar.g() - 1) <= j) {
                        crb crbVar2 = this.T;
                        long j2 = this.b0;
                        if ((crbVar2 == null || crbVar2.g() <= 0 || crbVar2.e(crbVar2.g() - 1) <= j2) && this.R != null) {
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
            wqb wqbVar = this.Q;
            wqbVar.getClass();
            wqbVar.release();
            this.Q = null;
            this.P = (byte) 0;
        }
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        this.b0 = j;
        e73 e73Var = this.M;
        if (e73Var != null) {
            e73Var.clear();
        }
        L();
        this.Y = false;
        this.Z = false;
        this.c0 = -9223372036854775807L;
        is4 is4Var = this.a0;
        if (is4Var != null && !Objects.equals(is4Var.t, "application/x-media3-cues")) {
            if (this.P != 0) {
                Q();
                wqb wqbVar = this.Q;
                wqbVar.getClass();
                wqbVar.release();
                this.Q = null;
                this.P = (byte) 0;
                O();
                return;
            }
            Q();
            wqb wqbVar2 = this.Q;
            wqbVar2.getClass();
            wqbVar2.flush();
            wqbVar2.a(this.x);
        }
    }

    @Override
    public final void y(is4[] is4VarArr, long j, long j2, f77 f77Var) {
        e73 wl9Var;
        is4 is4Var = is4VarArr[0];
        this.a0 = is4Var;
        if (!Objects.equals(is4Var.t, "application/x-media3-cues")) {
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
            wl9Var = new oa7();
        } else {
            wl9Var = new wl9((byte) 0);
        }
        this.M = wl9Var;
    }
}
