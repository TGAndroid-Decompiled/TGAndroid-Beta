package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class tn7 extends ui0 implements Handler.Callback {
    public final d8i N;
    public final z94 O;
    public final Handler P;
    public final qn7 Q;
    public h1i R;
    public boolean S;
    public boolean T;
    public long U;
    public on7 V;
    public long W;

    public tn7(z94 z94Var, Looper looper) {
        super(5);
        Handler handler;
        d8i d8iVar = d8i.d;
        this.O = z94Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = lbf.a;
            handler = new Handler(looper, this);
        }
        this.P = handler;
        this.N = d8iVar;
        this.Q = new qn7();
        this.W = -9223372036854775807L;
    }

    @Override
    public final void B(long r12, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tn7.B(long, long):void");
    }

    @Override
    public final int G(et4 et4Var) {
        int i;
        if (this.N.j(et4Var)) {
            if (et4Var.X == 0) {
                i = 4;
            } else {
                i = 2;
            }
            return y69.b(i, 0, 0, 0);
        }
        return y69.b(0, 0, 0, 0);
    }

    public final void K(on7 on7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            mn7[] mn7VarArr = on7Var.a;
            if (i < mn7VarArr.length) {
                et4 a = mn7VarArr[i].a();
                if (a != null) {
                    d8i d8iVar = this.N;
                    if (d8iVar.j(a)) {
                        h1i c = d8iVar.c(a);
                        byte[] c2 = mn7VarArr[i].c();
                        c2.getClass();
                        qn7 qn7Var = this.Q;
                        qn7Var.clear();
                        qn7Var.b(c2.length);
                        ByteBuffer byteBuffer = qn7Var.c;
                        String str = lbf.a;
                        byteBuffer.put(c2);
                        qn7Var.c();
                        on7 a2 = c.a(qn7Var);
                        if (a2 != null) {
                            K(a2, arrayList);
                        }
                        i++;
                    }
                }
                arrayList.add(mn7VarArr[i]);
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
        wyh.q(z);
        if (this.W != -9223372036854775807L) {
            z2 = true;
        }
        wyh.q(z2);
        return j - this.W;
    }

    public final void M(on7 on7Var) {
        z94 z94Var = this.O;
        fa4 fa4Var = z94Var.a;
        c17 c17Var = fa4Var.o0;
        df6 df6Var = fa4Var.m;
        a17 a = c17Var.a();
        int i = 0;
        while (true) {
            mn7[] mn7VarArr = on7Var.a;
            if (i >= mn7VarArr.length) {
                break;
            }
            mn7VarArr[i].b(a);
            i++;
        }
        fa4Var.o0 = new c17(a);
        c17 S0 = fa4Var.S0();
        if (!S0.equals(fa4Var.Q)) {
            fa4Var.Q = S0;
            df6Var.c(14, new uu3(z94Var, (byte) 14));
        }
        df6Var.c(28, new uu3(on7Var, (byte) 15));
        df6Var.b();
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((on7) message.obj);
            return true;
        }
        rfe.a();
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
    public final void y(et4[] et4VarArr, long j, long j2, h77 h77Var) {
        this.R = this.N.c(et4VarArr[0]);
        on7 on7Var = this.V;
        if (on7Var != null) {
            long j3 = on7Var.b;
            long j4 = (this.W + j3) - j2;
            if (j3 != j4) {
                on7Var = new on7(j4, on7Var.a);
            }
            this.V = on7Var;
        }
        this.W = j2;
    }
}
