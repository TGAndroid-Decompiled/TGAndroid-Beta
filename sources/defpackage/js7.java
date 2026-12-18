package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class js7 extends qi0 implements Handler.Callback {
    public final jsf N;
    public final pc4 O;
    public final Handler P;
    public final gs7 Q;
    public clf R;
    public boolean S;
    public boolean T;
    public long U;
    public es7 V;
    public long W;

    public js7(pc4 pc4Var, Looper looper) {
        super(5);
        Handler handler;
        jsf jsfVar = jsf.d;
        this.O = pc4Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = ovc.a;
            handler = new Handler(looper, this);
        }
        this.P = handler;
        this.N = jsfVar;
        this.Q = new gs7();
        this.W = -9223372036854775807L;
    }

    @Override
    public final void B(long r12, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.js7.B(long, long):void");
    }

    @Override
    public final int G(ew4 ew4Var) {
        int i;
        if (this.N.s(ew4Var)) {
            if (ew4Var.X == 0) {
                i = 4;
            } else {
                i = 2;
            }
            return le9.c(i, 0, 0, 0);
        }
        return le9.c(0, 0, 0, 0);
    }

    public final void K(es7 es7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            cs7[] cs7VarArr = es7Var.a;
            if (i < cs7VarArr.length) {
                ew4 a = cs7VarArr[i].a();
                if (a != null) {
                    jsf jsfVar = this.N;
                    if (jsfVar.s(a)) {
                        clf x1 = jsfVar.x1(a);
                        byte[] c = cs7VarArr[i].c();
                        c.getClass();
                        gs7 gs7Var = this.Q;
                        gs7Var.clear();
                        gs7Var.c(c.length);
                        ByteBuffer byteBuffer = gs7Var.c;
                        String str = ovc.a;
                        byteBuffer.put(c);
                        gs7Var.e();
                        es7 a2 = x1.a(gs7Var);
                        if (a2 != null) {
                            K(a2, arrayList);
                        }
                        i++;
                    }
                }
                arrayList.add(cs7VarArr[i]);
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
        nif.q(z);
        if (this.W != -9223372036854775807L) {
            z2 = true;
        }
        nif.q(z2);
        return j - this.W;
    }

    public final void M(es7 es7Var) {
        pc4 pc4Var = this.O;
        vc4 vc4Var = pc4Var.a;
        o57 o57Var = vc4Var.o0;
        bk6 bk6Var = vc4Var.m;
        m57 a = o57Var.a();
        int i = 0;
        while (true) {
            cs7[] cs7VarArr = es7Var.a;
            if (i >= cs7VarArr.length) {
                break;
            }
            cs7VarArr[i].b(a);
            i++;
        }
        vc4Var.o0 = new o57(a);
        o57 S0 = vc4Var.S0();
        if (!S0.equals(vc4Var.Q)) {
            vc4Var.Q = S0;
            bk6Var.c(14, new b04(pc4Var, (byte) 11));
        }
        bk6Var.c(28, new b04(es7Var, (byte) 12));
        bk6Var.b();
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((es7) message.obj);
            return true;
        }
        wzb.a();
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
    public final void s(long j, boolean z, boolean z2) {
        this.V = null;
        this.S = false;
        this.T = false;
    }

    @Override
    public final void y(ew4[] ew4VarArr, long j, long j2, sb7 sb7Var) {
        this.R = this.N.x1(ew4VarArr[0]);
        es7 es7Var = this.V;
        if (es7Var != null) {
            long j3 = es7Var.b;
            long j4 = (this.W + j3) - j2;
            if (j3 != j4) {
                es7Var = new es7(j4, es7Var.a);
            }
            this.V = es7Var;
        }
        this.W = j2;
    }
}
