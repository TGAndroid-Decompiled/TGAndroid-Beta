package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;
public final class urb extends sh0 implements Handler.Callback {
    public final raf K;
    public final rb3 L;
    public n63 M;
    public final yt8 N;
    public boolean O;
    public byte P;
    public fkb Q;
    public kkb R;
    public lkb S;
    public lkb T;
    public int U;
    public final Handler V;
    public final o84 W;
    public final em4 X;
    public boolean Y;
    public boolean Z;
    public dr4 a0;
    public long b0;
    public long c0;

    public urb(o84 o84Var, Looper looper) {
        super(3);
        Handler handler;
        yt8 yt8Var = hkb.A;
        this.W = o84Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = hic.a;
            handler = new Handler(looper, this);
        }
        this.V = handler;
        this.N = yt8Var;
        this.K = new raf((byte) 16);
        this.L = new rb3(1, 0);
        this.X = new em4((byte) 3, false);
        this.c0 = -9223372036854775807L;
        this.b0 = -9223372036854775807L;
    }

    @Override
    public final void B(long r23, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.urb.B(long, long):void");
    }

    @Override
    public final int G(dr4 dr4Var) {
        int i;
        boolean equals = Objects.equals(dr4Var.t, "application/x-media3-cues");
        String str = dr4Var.t;
        if (!equals) {
            yt8 yt8Var = this.N;
            yt8Var.getClass();
            if (!((mpf) yt8Var.b).k(dr4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                if (jk7.l(str)) {
                    return ny6.a(1, 0, 0, 0);
                }
                return ny6.a(0, 0, 0, 0);
            }
        }
        if (dr4Var.X == 0) {
            i = 4;
        } else {
            i = 2;
        }
        return ny6.a(i, 0, 0, 0);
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
        knb.g(b6f.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        hs5 hs5Var = js5.b;
        m63 m63Var = new m63(N(this.b0), te9.e);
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
        if (this.U >= this.S.g()) {
            return Long.MAX_VALUE;
        }
        return this.S.d(this.U);
    }

    public final long N(long j) {
        boolean z;
        if (j != -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        w2f.p(z);
        return j - this.w;
    }

    public final void O() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.urb.O():void");
    }

    public final void P(m63 m63Var) {
        te9 te9Var = m63Var.a;
        o84 o84Var = this.W;
        o84Var.a.m.e(27, new iw3(te9Var, (byte) 14));
        t84 t84Var = o84Var.a;
        t84Var.e0 = m63Var;
        t84Var.m.e(27, new iw3(m63Var, (byte) 11));
    }

    public final void Q() {
        this.R = null;
        this.U = -1;
        lkb lkbVar = this.S;
        if (lkbVar != null) {
            lkbVar.release();
            this.S = null;
        }
        lkb lkbVar2 = this.T;
        if (lkbVar2 != null) {
            lkbVar2.release();
            this.T = null;
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((m63) message.obj);
            return true;
        }
        knb.c();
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
        dr4 dr4Var = this.a0;
        if (dr4Var != null) {
            if (Objects.equals(dr4Var.t, "application/x-media3-cues")) {
                n63 n63Var = this.M;
                n63Var.getClass();
                if (n63Var.a(this.b0) == Long.MIN_VALUE) {
                    try {
                        ky9 ky9Var = this.r;
                        ky9Var.getClass();
                        ky9Var.g();
                        return true;
                    } catch (IOException unused) {
                        return false;
                    }
                }
            } else if (!this.Z) {
                if (this.Y) {
                    lkb lkbVar = this.S;
                    long j = this.b0;
                    if (lkbVar == null || lkbVar.g() <= 0 || lkbVar.d(lkbVar.g() - 1) <= j) {
                        lkb lkbVar2 = this.T;
                        long j2 = this.b0;
                        if ((lkbVar2 == null || lkbVar2.g() <= 0 || lkbVar2.d(lkbVar2.g() - 1) <= j2) && this.R != null) {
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
            fkb fkbVar = this.Q;
            fkbVar.getClass();
            fkbVar.release();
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
        dr4 dr4Var = this.a0;
        if (dr4Var != null && !Objects.equals(dr4Var.t, "application/x-media3-cues")) {
            if (this.P != 0) {
                Q();
                fkb fkbVar = this.Q;
                fkbVar.getClass();
                fkbVar.release();
                this.Q = null;
                this.P = (byte) 0;
                O();
                return;
            }
            Q();
            fkb fkbVar2 = this.Q;
            fkbVar2.getClass();
            fkbVar2.flush();
            fkbVar2.a(this.x);
        }
    }

    @Override
    public final void y(dr4[] dr4VarArr, long j, long j2, s37 s37Var) {
        n63 fj2Var;
        dr4 dr4Var = dr4VarArr[0];
        this.a0 = dr4Var;
        if (!Objects.equals(dr4Var.t, "application/x-media3-cues")) {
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
            fj2Var = new c77();
        } else {
            fj2Var = new fj2((byte) 3);
        }
        this.M = fj2Var;
    }
}
