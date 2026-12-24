package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class vt7 extends qj0 implements Handler.Callback {
    public final wuf N;
    public final ud4 O;
    public final Handler P;
    public final st7 Q;
    public pnf R;
    public boolean S;
    public boolean T;
    public long U;
    public qt7 V;
    public long W;

    public vt7(ud4 ud4Var, Looper looper) {
        super(5);
        Handler handler;
        wuf wufVar = wuf.d;
        this.O = ud4Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = ayc.a;
            handler = new Handler(looper, this);
        }
        this.P = handler;
        this.N = wufVar;
        this.Q = new st7();
        this.W = -9223372036854775807L;
    }

    @Override
    public final void B(long r12, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vt7.B(long, long):void");
    }

    @Override
    public final int G(ix4 ix4Var) {
        int i;
        if (this.N.t(ix4Var)) {
            if (ix4Var.X == 0) {
                i = 4;
            } else {
                i = 2;
            }
            return dg9.b(i, 0, 0, 0);
        }
        return dg9.b(0, 0, 0, 0);
    }

    public final void K(qt7 qt7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            ot7[] ot7VarArr = qt7Var.a;
            if (i < ot7VarArr.length) {
                ix4 a = ot7VarArr[i].a();
                if (a != null) {
                    wuf wufVar = this.N;
                    if (wufVar.t(a)) {
                        pnf i1 = wufVar.i1(a);
                        byte[] c = ot7VarArr[i].c();
                        c.getClass();
                        st7 st7Var = this.Q;
                        st7Var.clear();
                        st7Var.b(c.length);
                        ByteBuffer byteBuffer = st7Var.c;
                        String str = ayc.a;
                        byteBuffer.put(c);
                        st7Var.c();
                        qt7 a2 = i1.a(st7Var);
                        if (a2 != null) {
                            K(a2, arrayList);
                        }
                        i++;
                    }
                }
                arrayList.add(ot7VarArr[i]);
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
        alf.q(z);
        if (this.W != -9223372036854775807L) {
            z2 = true;
        }
        alf.q(z2);
        return j - this.W;
    }

    public final void M(qt7 qt7Var) {
        ud4 ud4Var = this.O;
        ae4 ae4Var = ud4Var.a;
        a77 a77Var = ae4Var.o0;
        kl6 kl6Var = ae4Var.m;
        y67 a = a77Var.a();
        int i = 0;
        while (true) {
            ot7[] ot7VarArr = qt7Var.a;
            if (i >= ot7VarArr.length) {
                break;
            }
            ot7VarArr[i].b(a);
            i++;
        }
        ae4Var.o0 = new a77(a);
        a77 S0 = ae4Var.S0();
        if (!S0.equals(ae4Var.Q)) {
            ae4Var.Q = S0;
            kl6Var.c(14, new ay3(ud4Var, (byte) 14));
        }
        kl6Var.c(28, new ay3(qt7Var, (byte) 15));
        kl6Var.b();
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((qt7) message.obj);
            return true;
        }
        w5c.e();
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
    public final void o() {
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
    public final void y(ix4[] ix4VarArr, long j, long j2, fd7 fd7Var) {
        this.R = this.N.i1(ix4VarArr[0]);
        qt7 qt7Var = this.V;
        if (qt7Var != null) {
            long j3 = qt7Var.b;
            long j4 = (this.W + j3) - j2;
            if (j3 != j4) {
                qt7Var = new qt7(j4, qt7Var.a);
            }
            this.V = qt7Var;
        }
        this.W = j2;
    }
}
