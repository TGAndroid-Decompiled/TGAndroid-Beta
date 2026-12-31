package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class nj7 extends oi0 implements Handler.Callback {
    public final rfi N;
    public final y74 O;
    public final Handler P;
    public final kj7 Q;
    public k9i R;
    public boolean S;
    public boolean T;
    public long U;
    public ij7 V;
    public long W;

    public nj7(y74 y74Var, Looper looper) {
        super(5);
        Handler handler;
        rfi rfiVar = rfi.c;
        this.O = y74Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = pjf.a;
            handler = new Handler(looper, this);
        }
        this.P = handler;
        this.N = rfiVar;
        this.Q = new kj7();
        this.W = -9223372036854775807L;
    }

    @Override
    public final void B(long r12, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nj7.B(long, long):void");
    }

    @Override
    public final int G(qq4 qq4Var) {
        int i;
        if (this.N.j(qq4Var)) {
            if (qq4Var.X == 0) {
                i = 4;
            } else {
                i = 2;
            }
            return dd8.b(i, 0, 0, 0);
        }
        return dd8.b(0, 0, 0, 0);
    }

    public final void K(ij7 ij7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            gj7[] gj7VarArr = ij7Var.a;
            if (i < gj7VarArr.length) {
                qq4 a = gj7VarArr[i].a();
                if (a != null) {
                    rfi rfiVar = this.N;
                    if (rfiVar.j(a)) {
                        k9i c = rfiVar.c(a);
                        byte[] c2 = gj7VarArr[i].c();
                        c2.getClass();
                        kj7 kj7Var = this.Q;
                        kj7Var.clear();
                        kj7Var.b(c2.length);
                        ByteBuffer byteBuffer = kj7Var.c;
                        String str = pjf.a;
                        byteBuffer.put(c2);
                        kj7Var.c();
                        ij7 a2 = c.a(kj7Var);
                        if (a2 != null) {
                            K(a2, arrayList);
                        }
                        i++;
                    }
                }
                arrayList.add(gj7VarArr[i]);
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
        a7i.q(z);
        if (this.W != -9223372036854775807L) {
            z2 = true;
        }
        a7i.q(z2);
        return j - this.W;
    }

    public final void M(ij7 ij7Var) {
        y74 y74Var = this.O;
        e84 e84Var = y74Var.a;
        ex6 ex6Var = e84Var.o0;
        pb6 pb6Var = e84Var.m;
        cx6 a = ex6Var.a();
        int i = 0;
        while (true) {
            gj7[] gj7VarArr = ij7Var.a;
            if (i >= gj7VarArr.length) {
                break;
            }
            gj7VarArr[i].b(a);
            i++;
        }
        e84Var.o0 = new ex6(a);
        ex6 S0 = e84Var.S0();
        if (!S0.equals(e84Var.Q)) {
            e84Var.Q = S0;
            pb6Var.c(14, new et3(y74Var, (byte) 14));
        }
        pb6Var.c(28, new et3(ij7Var, (byte) 15));
        pb6Var.b();
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((ij7) message.obj);
            return true;
        }
        une.a();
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
    public final void y(qq4[] qq4VarArr, long j, long j2, k37 k37Var) {
        this.R = this.N.c(qq4VarArr[0]);
        ij7 ij7Var = this.V;
        if (ij7Var != null) {
            long j3 = ij7Var.b;
            long j4 = (this.W + j3) - j2;
            if (j3 != j4) {
                ij7Var = new ij7(j4, ij7Var.a);
            }
            this.V = ij7Var;
        }
        this.W = j2;
    }
}
