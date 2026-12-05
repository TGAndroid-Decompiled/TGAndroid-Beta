package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class qk7 extends th0 implements Handler.Callback {
    public final fcf K;
    public final o84 L;
    public final Handler M;
    public final nk7 N;
    public l7f O;
    public boolean P;
    public boolean Q;
    public long R;
    public lk7 S;
    public long T;

    public qk7(o84 o84Var, Looper looper) {
        super(5);
        Handler handler;
        fcf fcfVar = fcf.d;
        this.L = o84Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = wjc.a;
            handler = new Handler(looper, this);
        }
        this.M = handler;
        this.K = fcfVar;
        this.N = new nk7();
        this.T = -9223372036854775807L;
    }

    @Override
    public final void B(long r12, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qk7.B(long, long):void");
    }

    @Override
    public final int G(mr4 mr4Var) {
        int i;
        if (this.K.m(mr4Var)) {
            if (mr4Var.X == 0) {
                i = 4;
            } else {
                i = 2;
            }
            return wx6.a(i, 0, 0, 0);
        }
        return wx6.a(0, 0, 0, 0);
    }

    public final void K(lk7 lk7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            jk7[] jk7VarArr = lk7Var.a;
            if (i < jk7VarArr.length) {
                mr4 a = jk7VarArr[i].a();
                if (a != null) {
                    fcf fcfVar = this.K;
                    if (fcfVar.m(a)) {
                        l7f e = fcfVar.e(a);
                        byte[] c = jk7VarArr[i].c();
                        c.getClass();
                        nk7 nk7Var = this.N;
                        nk7Var.clear();
                        nk7Var.b(c.length);
                        ByteBuffer byteBuffer = nk7Var.c;
                        String str = wjc.a;
                        byteBuffer.put(c);
                        nk7Var.c();
                        lk7 a2 = e.a(nk7Var);
                        if (a2 != null) {
                            K(a2, arrayList);
                        }
                        i++;
                    }
                }
                arrayList.add(jk7VarArr[i]);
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
        q4f.p(z);
        if (this.T != -9223372036854775807L) {
            z2 = true;
        }
        q4f.p(z2);
        return j - this.T;
    }

    public final void M(lk7 lk7Var) {
        o84 o84Var = this.L;
        t84 t84Var = o84Var.a;
        vx6 vx6Var = t84Var.o0;
        nc6 nc6Var = t84Var.m;
        tx6 a = vx6Var.a();
        int i = 0;
        while (true) {
            jk7[] jk7VarArr = lk7Var.a;
            if (i >= jk7VarArr.length) {
                break;
            }
            jk7VarArr[i].b(a);
            i++;
        }
        t84Var.o0 = new vx6(a);
        vx6 S0 = t84Var.S0();
        if (!S0.equals(t84Var.Q)) {
            t84Var.Q = S0;
            nc6Var.c(14, new kw3(o84Var, (byte) 12));
        }
        nc6Var.c(28, new kw3(lk7Var, (byte) 13));
        nc6Var.b();
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((lk7) message.obj);
            return true;
        }
        xob.b();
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
    public final void y(mr4[] mr4VarArr, long j, long j2, d47 d47Var) {
        this.O = this.K.e(mr4VarArr[0]);
        lk7 lk7Var = this.S;
        if (lk7Var != null) {
            long j3 = lk7Var.b;
            long j4 = (this.T + j3) - j2;
            if (j3 != j4) {
                lk7Var = new lk7(j4, lk7Var.a);
            }
            this.S = lk7Var;
        }
        this.T = j2;
    }
}
