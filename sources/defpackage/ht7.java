package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class ht7 extends qj0 implements Handler.Callback {
    public final ntf N;
    public final sd4 O;
    public final Handler P;
    public final et7 Q;
    public hmf R;
    public boolean S;
    public boolean T;
    public long U;
    public ct7 V;
    public long W;

    public ht7(sd4 sd4Var, Looper looper) {
        super(5);
        Handler handler;
        ntf ntfVar = ntf.d;
        this.O = sd4Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = swc.a;
            handler = new Handler(looper, this);
        }
        this.P = handler;
        this.N = ntfVar;
        this.Q = new et7();
        this.W = -9223372036854775807L;
    }

    @Override
    public final void B(long r12, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ht7.B(long, long):void");
    }

    @Override
    public final int G(gx4 gx4Var) {
        int i;
        if (this.N.t(gx4Var)) {
            if (gx4Var.X == 0) {
                i = 4;
            } else {
                i = 2;
            }
            return hd9.b(i, 0, 0, 0);
        }
        return hd9.b(0, 0, 0, 0);
    }

    public final void K(ct7 ct7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            at7[] at7VarArr = ct7Var.a;
            if (i < at7VarArr.length) {
                gx4 a = at7VarArr[i].a();
                if (a != null) {
                    ntf ntfVar = this.N;
                    if (ntfVar.t(a)) {
                        hmf h1 = ntfVar.h1(a);
                        byte[] c = at7VarArr[i].c();
                        c.getClass();
                        et7 et7Var = this.Q;
                        et7Var.clear();
                        et7Var.b(c.length);
                        ByteBuffer byteBuffer = et7Var.c;
                        String str = swc.a;
                        byteBuffer.put(c);
                        et7Var.c();
                        ct7 a2 = h1.a(et7Var);
                        if (a2 != null) {
                            K(a2, arrayList);
                        }
                        i++;
                    }
                }
                arrayList.add(at7VarArr[i]);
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
        tjf.q(z);
        if (this.W != -9223372036854775807L) {
            z2 = true;
        }
        tjf.q(z2);
        return j - this.W;
    }

    public final void M(ct7 ct7Var) {
        sd4 sd4Var = this.O;
        yd4 yd4Var = sd4Var.a;
        l67 l67Var = yd4Var.o0;
        il6 il6Var = yd4Var.m;
        j67 a = l67Var.a();
        int i = 0;
        while (true) {
            at7[] at7VarArr = ct7Var.a;
            if (i >= at7VarArr.length) {
                break;
            }
            at7VarArr[i].b(a);
            i++;
        }
        yd4Var.o0 = new l67(a);
        l67 S0 = yd4Var.S0();
        if (!S0.equals(yd4Var.Q)) {
            yd4Var.Q = S0;
            il6Var.c(14, new yx3(sd4Var, (byte) 14));
        }
        il6Var.c(28, new yx3(ct7Var, (byte) 15));
        il6Var.b();
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((ct7) message.obj);
            return true;
        }
        qac.e();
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
    public final void y(gx4[] gx4VarArr, long j, long j2, qc7 qc7Var) {
        this.R = this.N.h1(gx4VarArr[0]);
        ct7 ct7Var = this.V;
        if (ct7Var != null) {
            long j3 = ct7Var.b;
            long j4 = (this.W + j3) - j2;
            if (j3 != j4) {
                ct7Var = new ct7(j4, ct7Var.a);
            }
            this.V = ct7Var;
        }
        this.W = j2;
    }
}
