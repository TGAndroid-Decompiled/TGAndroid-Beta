package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class di7 extends vh0 implements Handler.Callback {
    public final i7f K;
    public final q74 L;
    public final Handler M;
    public final ai7 N;
    public i2f O;
    public boolean P;
    public boolean Q;
    public long R;
    public yh7 S;
    public long T;

    public di7(q74 q74Var, Looper looper) {
        super(5);
        Handler handler;
        i7f i7fVar = i7f.d;
        this.L = q74Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = ifc.a;
            handler = new Handler(looper, this);
        }
        this.M = handler;
        this.K = i7fVar;
        this.N = new ai7();
        this.T = -9223372036854775807L;
    }

    @Override
    public final void B(long r12, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.di7.B(long, long):void");
    }

    @Override
    public final int G(np4 np4Var) {
        int i;
        if (this.K.n(np4Var)) {
            if (np4Var.X == 0) {
                i = 4;
            } else {
                i = 2;
            }
            return ow6.a(i, 0, 0, 0);
        }
        return ow6.a(0, 0, 0, 0);
    }

    public final void K(yh7 yh7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            wh7[] wh7VarArr = yh7Var.a;
            if (i < wh7VarArr.length) {
                np4 a = wh7VarArr[i].a();
                if (a != null) {
                    i7f i7fVar = this.K;
                    if (i7fVar.n(a)) {
                        i2f j = i7fVar.j(a);
                        byte[] c = wh7VarArr[i].c();
                        c.getClass();
                        ai7 ai7Var = this.N;
                        ai7Var.clear();
                        ai7Var.c(c.length);
                        ByteBuffer byteBuffer = ai7Var.c;
                        String str = ifc.a;
                        byteBuffer.put(c);
                        ai7Var.d();
                        yh7 a2 = j.a(ai7Var);
                        if (a2 != null) {
                            K(a2, arrayList);
                        }
                        i++;
                    }
                }
                arrayList.add(wh7VarArr[i]);
                i++;
            } else {
                return;
            }
        }
    }

    public final long L(long j) {
        boolean z;
        boolean z2 = false;
        if (j != -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        kze.p(z);
        if (this.T != -9223372036854775807L) {
            z2 = true;
        }
        kze.p(z2);
        return j - this.T;
    }

    public final void M(yh7 yh7Var) {
        q74 q74Var = this.L;
        v74 v74Var = q74Var.a;
        lv6 lv6Var = v74Var.o0;
        ca6 ca6Var = v74Var.m;
        jv6 a = lv6Var.a();
        int i = 0;
        while (true) {
            wh7[] wh7VarArr = yh7Var.a;
            if (i >= wh7VarArr.length) {
                break;
            }
            wh7VarArr[i].b(a);
            i++;
        }
        v74Var.o0 = new lv6(a);
        lv6 S0 = v74Var.S0();
        if (!S0.equals(v74Var.Q)) {
            v74Var.Q = S0;
            ca6Var.c(14, new ks3(q74Var, (byte) 14));
        }
        ca6Var.c(28, new ks3(yh7Var, (byte) 15));
        ca6Var.b();
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((yh7) message.obj);
            return true;
        }
        okb.c();
        return false;
    }

    @Override
    public final String l() {
        return "MetadataRenderer";
    }

    @Override
    public final boolean n() {
        return this.Q;
    }

    @Override
    public final boolean o() {
        return true;
    }

    @Override
    public final void q() {
        this.S = null;
        this.O = null;
        this.T = -9223372036854775807L;
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        this.S = null;
        this.P = false;
        this.Q = false;
    }

    @Override
    public final void y(np4[] np4VarArr, long j, long j2, s17 s17Var) {
        this.O = this.K.j(np4VarArr[0]);
        yh7 yh7Var = this.S;
        if (yh7Var != null) {
            long j3 = yh7Var.b;
            long j4 = (this.T + j3) - j2;
            if (j3 != j4) {
                yh7Var = new yh7(j4, yh7Var.a);
            }
            this.S = yh7Var;
        }
        this.T = j2;
    }
}
