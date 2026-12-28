package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class om7 extends ui0 implements Handler.Callback {
    public final k4i N;
    public final y94 O;
    public final Handler P;
    public final lm7 Q;
    public pxh R;
    public boolean S;
    public boolean T;
    public long U;
    public jm7 V;
    public long W;

    public om7(y94 y94Var, Looper looper) {
        super(5);
        Handler handler;
        k4i k4iVar = k4i.d;
        this.O = y94Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = t7f.a;
            handler = new Handler(looper, this);
        }
        this.P = handler;
        this.N = k4iVar;
        this.Q = new lm7();
        this.W = -9223372036854775807L;
    }

    @Override
    public final void B(long r12, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om7.B(long, long):void");
    }

    @Override
    public final int G(dt4 dt4Var) {
        int i;
        if (this.N.j(dt4Var)) {
            if (dt4Var.X == 0) {
                i = 4;
            } else {
                i = 2;
            }
            return g59.b(i, 0, 0, 0);
        }
        return g59.b(0, 0, 0, 0);
    }

    public final void K(jm7 jm7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            hm7[] hm7VarArr = jm7Var.a;
            if (i < hm7VarArr.length) {
                dt4 a = hm7VarArr[i].a();
                if (a != null) {
                    k4i k4iVar = this.N;
                    if (k4iVar.j(a)) {
                        pxh c = k4iVar.c(a);
                        byte[] c2 = hm7VarArr[i].c();
                        c2.getClass();
                        lm7 lm7Var = this.Q;
                        lm7Var.clear();
                        lm7Var.b(c2.length);
                        ByteBuffer byteBuffer = lm7Var.c;
                        String str = t7f.a;
                        byteBuffer.put(c2);
                        lm7Var.c();
                        jm7 a2 = c.a(lm7Var);
                        if (a2 != null) {
                            K(a2, arrayList);
                        }
                        i++;
                    }
                }
                arrayList.add(hm7VarArr[i]);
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
        evh.q(z);
        if (this.W != -9223372036854775807L) {
            z2 = true;
        }
        evh.q(z2);
        return j - this.W;
    }

    public final void M(jm7 jm7Var) {
        y94 y94Var = this.O;
        ea4 ea4Var = y94Var.a;
        vz6 vz6Var = ea4Var.o0;
        ze6 ze6Var = ea4Var.m;
        tz6 a = vz6Var.a();
        int i = 0;
        while (true) {
            hm7[] hm7VarArr = jm7Var.a;
            if (i >= hm7VarArr.length) {
                break;
            }
            hm7VarArr[i].b(a);
            i++;
        }
        ea4Var.o0 = new vz6(a);
        vz6 S0 = ea4Var.S0();
        if (!S0.equals(ea4Var.Q)) {
            ea4Var.Q = S0;
            ze6Var.c(14, new tu3(y94Var, (byte) 14));
        }
        ze6Var.c(28, new tu3(jm7Var, (byte) 15));
        ze6Var.b();
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((jm7) message.obj);
            return true;
        }
        vce.a();
        return false;
    }

    @Override
    public final String i() {
        return "MetadataRenderer";
    }

    @Override
    public final boolean l() {
        return this.T;
    }

    @Override
    public final boolean m() {
        return true;
    }

    @Override
    public final void p() {
        this.V = null;
        this.R = null;
        this.W = -9223372036854775807L;
    }

    @Override
    public final void r(long j, boolean z, boolean z2) {
        this.V = null;
        this.S = false;
        this.T = false;
    }

    @Override
    public final void y(dt4[] dt4VarArr, long j, long j2, a67 a67Var) {
        this.R = this.N.c(dt4VarArr[0]);
        jm7 jm7Var = this.V;
        if (jm7Var != null) {
            long j3 = jm7Var.b;
            long j4 = (this.W + j3) - j2;
            if (j3 != j4) {
                jm7Var = new jm7(j4, jm7Var.a);
            }
            this.V = jm7Var;
        }
        this.W = j2;
    }
}
