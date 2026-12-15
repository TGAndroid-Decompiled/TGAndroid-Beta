package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class sm7 extends ei0 implements Handler.Callback {
    public final cff K;
    public final m94 L;
    public final Handler M;
    public final pm7 N;
    public maf O;
    public boolean P;
    public boolean Q;
    public long R;
    public nm7 S;
    public long T;

    public sm7(m94 m94Var, Looper looper) {
        super(5);
        Handler handler;
        cff cffVar = cff.d;
        this.L = m94Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = smc.a;
            handler = new Handler(looper, this);
        }
        this.M = handler;
        this.K = cffVar;
        this.N = new pm7();
        this.T = -9223372036854775807L;
    }

    @Override
    public final void B(long r12, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sm7.B(long, long):void");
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
            return g37.a(i, 0, 0, 0);
        }
        return g37.a(0, 0, 0, 0);
    }

    public final void K(nm7 nm7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            lm7[] lm7VarArr = nm7Var.a;
            if (i < lm7VarArr.length) {
                is4 a = lm7VarArr[i].a();
                if (a != null) {
                    cff cffVar = this.K;
                    if (cffVar.k(a)) {
                        maf g = cffVar.g(a);
                        byte[] c = lm7VarArr[i].c();
                        c.getClass();
                        pm7 pm7Var = this.N;
                        pm7Var.clear();
                        pm7Var.c(c.length);
                        ByteBuffer byteBuffer = pm7Var.c;
                        String str = smc.a;
                        byteBuffer.put(c);
                        pm7Var.e();
                        nm7 a2 = g.a(pm7Var);
                        if (a2 != null) {
                            K(a2, arrayList);
                        }
                        i++;
                    }
                }
                arrayList.add(lm7VarArr[i]);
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
        o7f.p(z);
        if (this.T != -9223372036854775807L) {
            z2 = true;
        }
        o7f.p(z2);
        return j - this.T;
    }

    public final void M(nm7 nm7Var) {
        m94 m94Var = this.L;
        r94 r94Var = m94Var.a;
        vz6 vz6Var = r94Var.o0;
        xe6 xe6Var = r94Var.m;
        tz6 a = vz6Var.a();
        int i = 0;
        while (true) {
            lm7[] lm7VarArr = nm7Var.a;
            if (i >= lm7VarArr.length) {
                break;
            }
            lm7VarArr[i].b(a);
            i++;
        }
        r94Var.o0 = new vz6(a);
        vz6 S0 = r94Var.S0();
        if (!S0.equals(r94Var.Q)) {
            r94Var.Q = S0;
            xe6Var.c(14, new hx3(m94Var, (byte) 12));
        }
        xe6Var.c(28, new hx3(nm7Var, (byte) 13));
        xe6Var.b();
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((nm7) message.obj);
            return true;
        }
        vrb.a();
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
    public final void y(is4[] is4VarArr, long j, long j2, c67 c67Var) {
        this.O = this.K.g(is4VarArr[0]);
        nm7 nm7Var = this.S;
        if (nm7Var != null) {
            long j3 = nm7Var.b;
            long j4 = (this.T + j3) - j2;
            if (j3 != j4) {
                nm7Var = new nm7(j4, nm7Var.a);
            }
            this.S = nm7Var;
        }
        this.T = j2;
    }
}
