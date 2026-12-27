package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class rt7 extends nj0 implements Handler.Callback {
    public final ceh N;
    public final nd4 O;
    public final Handler P;
    public final ot7 Q;
    public b7h R;
    public boolean S;
    public boolean T;
    public long U;
    public mt7 V;
    public long W;

    public rt7(nd4 nd4Var, Looper looper) {
        super(5);
        Handler handler;
        ceh cehVar = ceh.d;
        this.O = nd4Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = ghe.a;
            handler = new Handler(looper, this);
        }
        this.P = handler;
        this.N = cehVar;
        this.Q = new ot7();
        this.W = -9223372036854775807L;
    }

    @Override
    public final void B(long r12, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rt7.B(long, long):void");
    }

    @Override
    public final int G(cx4 cx4Var) {
        int i;
        if (this.N.t(cx4Var)) {
            if (cx4Var.X == 0) {
                i = 4;
            } else {
                i = 2;
            }
            return de9.b(i, 0, 0, 0);
        }
        return de9.b(0, 0, 0, 0);
    }

    public final void K(mt7 mt7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            kt7[] kt7VarArr = mt7Var.a;
            if (i < kt7VarArr.length) {
                cx4 a = kt7VarArr[i].a();
                if (a != null) {
                    ceh cehVar = this.N;
                    if (cehVar.t(a)) {
                        b7h d1 = cehVar.d1(a);
                        byte[] c = kt7VarArr[i].c();
                        c.getClass();
                        ot7 ot7Var = this.Q;
                        ot7Var.clear();
                        ot7Var.b(c.length);
                        ByteBuffer byteBuffer = ot7Var.c;
                        String str = ghe.a;
                        byteBuffer.put(c);
                        ot7Var.c();
                        mt7 a2 = d1.a(ot7Var);
                        if (a2 != null) {
                            K(a2, arrayList);
                        }
                        i++;
                    }
                }
                arrayList.add(kt7VarArr[i]);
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
        i4h.q(z);
        if (this.W != -9223372036854775807L) {
            z2 = true;
        }
        i4h.q(z2);
        return j - this.W;
    }

    public final void M(mt7 mt7Var) {
        nd4 nd4Var = this.O;
        td4 td4Var = nd4Var.a;
        t67 t67Var = td4Var.o0;
        el6 el6Var = td4Var.m;
        r67 a = t67Var.a();
        int i = 0;
        while (true) {
            kt7[] kt7VarArr = mt7Var.a;
            if (i >= kt7VarArr.length) {
                break;
            }
            kt7VarArr[i].b(a);
            i++;
        }
        td4Var.o0 = new t67(a);
        t67 S0 = td4Var.S0();
        if (!S0.equals(td4Var.Q)) {
            td4Var.Q = S0;
            el6Var.c(14, new ux3(nd4Var, (byte) 14));
        }
        el6Var.c(28, new ux3(mt7Var, (byte) 15));
        el6Var.b();
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((mt7) message.obj);
            return true;
        }
        dld.a();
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
    public final void s(long j, boolean z, boolean z2) {
        this.V = null;
        this.S = false;
        this.T = false;
    }

    @Override
    public final void y(cx4[] cx4VarArr, long j, long j2, xc7 xc7Var) {
        this.R = this.N.d1(cx4VarArr[0]);
        mt7 mt7Var = this.V;
        if (mt7Var != null) {
            long j3 = mt7Var.b;
            long j4 = (this.W + j3) - j2;
            if (j3 != j4) {
                mt7Var = new mt7(j4, mt7Var.a);
            }
            this.V = mt7Var;
        }
        this.W = j2;
    }
}
