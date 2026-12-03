package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class fk7 extends th0 implements Handler.Callback {
    public final qaf K;
    public final p84 L;
    public final Handler M;
    public final ck7 N;
    public s5f O;
    public boolean P;
    public boolean Q;
    public long R;
    public ak7 S;
    public long T;

    public fk7(p84 p84Var, Looper looper) {
        super(5);
        Handler handler;
        qaf qafVar = qaf.d;
        this.L = p84Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = hic.a;
            handler = new Handler(looper, this);
        }
        this.M = handler;
        this.K = qafVar;
        this.N = new ck7();
        this.T = -9223372036854775807L;
    }

    @Override
    public final void B(long r12, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fk7.B(long, long):void");
    }

    @Override
    public final int G(er4 er4Var) {
        int i;
        if (this.K.m(er4Var)) {
            if (er4Var.X == 0) {
                i = 4;
            } else {
                i = 2;
            }
            return x07.a(i, 0, 0, 0);
        }
        return x07.a(0, 0, 0, 0);
    }

    public final void K(ak7 ak7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            yj7[] yj7VarArr = ak7Var.a;
            if (i < yj7VarArr.length) {
                er4 a = yj7VarArr[i].a();
                if (a != null) {
                    qaf qafVar = this.K;
                    if (qafVar.m(a)) {
                        s5f j = qafVar.j(a);
                        byte[] c = yj7VarArr[i].c();
                        c.getClass();
                        ck7 ck7Var = this.N;
                        ck7Var.clear();
                        ck7Var.c(c.length);
                        ByteBuffer byteBuffer = ck7Var.c;
                        String str = hic.a;
                        byteBuffer.put(c);
                        ck7Var.e();
                        ak7 a2 = j.a(ck7Var);
                        if (a2 != null) {
                            K(a2, arrayList);
                        }
                        i++;
                    }
                }
                arrayList.add(yj7VarArr[i]);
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
        v2f.p(z);
        if (this.T != -9223372036854775807L) {
            z2 = true;
        }
        v2f.p(z2);
        return j - this.T;
    }

    public final void M(ak7 ak7Var) {
        p84 p84Var = this.L;
        u84 u84Var = p84Var.a;
        lx6 lx6Var = u84Var.o0;
        dc6 dc6Var = u84Var.m;
        jx6 a = lx6Var.a();
        int i = 0;
        while (true) {
            yj7[] yj7VarArr = ak7Var.a;
            if (i >= yj7VarArr.length) {
                break;
            }
            yj7VarArr[i].b(a);
            i++;
        }
        u84Var.o0 = new lx6(a);
        lx6 S0 = u84Var.S0();
        if (!S0.equals(u84Var.Q)) {
            u84Var.Q = S0;
            dc6Var.c(14, new jw3(p84Var, (byte) 12));
        }
        dc6Var.c(28, new jw3(ak7Var, (byte) 13));
        dc6Var.b();
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((ak7) message.obj);
            return true;
        }
        knb.c();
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
    public final void y(er4[] er4VarArr, long j, long j2, t37 t37Var) {
        this.O = this.K.j(er4VarArr[0]);
        ak7 ak7Var = this.S;
        if (ak7Var != null) {
            long j3 = ak7Var.b;
            long j4 = (this.T + j3) - j2;
            if (j3 != j4) {
                ak7Var = new ak7(j4, ak7Var.a);
            }
            this.S = ak7Var;
        }
        this.T = j2;
    }
}
