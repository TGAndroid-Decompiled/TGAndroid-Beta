package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class qm7 extends ei0 implements Handler.Callback {
    public final aff K;
    public final m94 L;
    public final Handler M;
    public final nm7 N;
    public kaf O;
    public boolean P;
    public boolean Q;
    public long R;
    public lm7 S;
    public long T;

    public qm7(m94 m94Var, Looper looper) {
        super(5);
        Handler handler;
        aff affVar = aff.d;
        this.L = m94Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = pmc.a;
            handler = new Handler(looper, this);
        }
        this.M = handler;
        this.K = affVar;
        this.N = new nm7();
        this.T = -9223372036854775807L;
    }

    @Override
    public final void B(long r12, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qm7.B(long, long):void");
    }

    @Override
    public final int G(is4 is4Var) {
        int i;
        if (this.K.k(is4Var)) {
            if (is4Var.X == 0) {
                i = 4;
            } else {
                i = 2;
            }
            return e37.a(i, 0, 0, 0);
        }
        return e37.a(0, 0, 0, 0);
    }

    public final void K(lm7 lm7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            jm7[] jm7VarArr = lm7Var.a;
            if (i < jm7VarArr.length) {
                is4 a = jm7VarArr[i].a();
                if (a != null) {
                    aff affVar = this.K;
                    if (affVar.k(a)) {
                        kaf g = affVar.g(a);
                        byte[] c = jm7VarArr[i].c();
                        c.getClass();
                        nm7 nm7Var = this.N;
                        nm7Var.clear();
                        nm7Var.c(c.length);
                        ByteBuffer byteBuffer = nm7Var.c;
                        String str = pmc.a;
                        byteBuffer.put(c);
                        nm7Var.e();
                        lm7 a2 = g.a(nm7Var);
                        if (a2 != null) {
                            K(a2, arrayList);
                        }
                        i++;
                    }
                }
                arrayList.add(jm7VarArr[i]);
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
        m7f.p(z);
        if (this.T != -9223372036854775807L) {
            z2 = true;
        }
        m7f.p(z2);
        return j - this.T;
    }

    public final void M(lm7 lm7Var) {
        m94 m94Var = this.L;
        r94 r94Var = m94Var.a;
        tz6 tz6Var = r94Var.o0;
        ve6 ve6Var = r94Var.m;
        rz6 a = tz6Var.a();
        int i = 0;
        while (true) {
            jm7[] jm7VarArr = lm7Var.a;
            if (i >= jm7VarArr.length) {
                break;
            }
            jm7VarArr[i].b(a);
            i++;
        }
        r94Var.o0 = new tz6(a);
        tz6 S0 = r94Var.S0();
        if (!S0.equals(r94Var.Q)) {
            r94Var.Q = S0;
            ve6Var.c(14, new hx3(m94Var, (byte) 12));
        }
        ve6Var.c(28, new hx3(lm7Var, (byte) 13));
        ve6Var.b();
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((lm7) message.obj);
            return true;
        }
        trb.a();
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
    public final void y(is4[] is4VarArr, long j, long j2, a67 a67Var) {
        this.O = this.K.g(is4VarArr[0]);
        lm7 lm7Var = this.S;
        if (lm7Var != null) {
            long j3 = lm7Var.b;
            long j4 = (this.T + j3) - j2;
            if (j3 != j4) {
                lm7Var = new lm7(j4, lm7Var.a);
            }
            this.S = lm7Var;
        }
        this.T = j2;
    }
}
