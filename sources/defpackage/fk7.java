package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class fk7 extends sh0 implements Handler.Callback {
    public final raf K;
    public final o84 L;
    public final Handler M;
    public final ck7 N;
    public t5f O;
    public boolean P;
    public boolean Q;
    public long R;
    public ak7 S;
    public long T;

    public fk7(o84 o84Var, Looper looper) {
        super(5);
        Handler handler;
        raf rafVar = raf.d;
        this.L = o84Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = hic.a;
            handler = new Handler(looper, this);
        }
        this.M = handler;
        this.K = rafVar;
        this.N = new ck7();
        this.T = -9223372036854775807L;
    }

    @Override
    public final void B(long r12, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fk7.B(long, long):void");
    }

    @Override
    public final int G(dr4 dr4Var) {
        int i;
        if (this.K.m(dr4Var)) {
            if (dr4Var.X == 0) {
                i = 4;
            } else {
                i = 2;
            }
            return ny6.a(i, 0, 0, 0);
        }
        return ny6.a(0, 0, 0, 0);
    }

    public final void K(ak7 ak7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            yj7[] yj7VarArr = ak7Var.a;
            if (i < yj7VarArr.length) {
                dr4 a = yj7VarArr[i].a();
                if (a != null) {
                    raf rafVar = this.K;
                    if (rafVar.m(a)) {
                        t5f j = rafVar.j(a);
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
        w2f.p(z);
        if (this.T != -9223372036854775807L) {
            z2 = true;
        }
        w2f.p(z2);
        return j - this.T;
    }

    public final void M(ak7 ak7Var) {
        o84 o84Var = this.L;
        t84 t84Var = o84Var.a;
        kx6 kx6Var = t84Var.o0;
        cc6 cc6Var = t84Var.m;
        ix6 a = kx6Var.a();
        int i = 0;
        while (true) {
            yj7[] yj7VarArr = ak7Var.a;
            if (i >= yj7VarArr.length) {
                break;
            }
            yj7VarArr[i].b(a);
            i++;
        }
        t84Var.o0 = new kx6(a);
        kx6 S0 = t84Var.S0();
        if (!S0.equals(t84Var.Q)) {
            t84Var.Q = S0;
            cc6Var.c(14, new iw3(o84Var, (byte) 12));
        }
        cc6Var.c(28, new iw3(ak7Var, (byte) 13));
        cc6Var.b();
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
    public final void y(dr4[] dr4VarArr, long j, long j2, s37 s37Var) {
        this.O = this.K.j(dr4VarArr[0]);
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
