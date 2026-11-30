package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class hh7 extends vg0 implements Handler.Callback {
    public final w6f K;
    public final w64 L;
    public final Handler M;
    public final eh7 N;
    public w1f O;
    public boolean P;
    public boolean Q;
    public long R;
    public ch7 S;
    public long T;

    public hh7(w64 w64Var, Looper looper) {
        super(5);
        Handler handler;
        w6f w6fVar = w6f.d;
        this.L = w64Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = xec.a;
            handler = new Handler(looper, this);
        }
        this.M = handler;
        this.K = w6fVar;
        this.N = new eh7();
        this.T = -9223372036854775807L;
    }

    @Override
    public final void B(long r12, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hh7.B(long, long):void");
    }

    @Override
    public final int G(ip4 ip4Var) {
        int i;
        if (this.K.o(ip4Var)) {
            if (ip4Var.X == 0) {
                i = 4;
            } else {
                i = 2;
            }
            return uv6.a(i, 0, 0, 0);
        }
        return uv6.a(0, 0, 0, 0);
    }

    public final void K(ch7 ch7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            ah7[] ah7VarArr = ch7Var.a;
            if (i < ah7VarArr.length) {
                ip4 a = ah7VarArr[i].a();
                if (a != null) {
                    w6f w6fVar = this.K;
                    if (w6fVar.o(a)) {
                        w1f k = w6fVar.k(a);
                        byte[] c = ah7VarArr[i].c();
                        c.getClass();
                        eh7 eh7Var = this.N;
                        eh7Var.clear();
                        eh7Var.c(c.length);
                        ByteBuffer byteBuffer = eh7Var.c;
                        String str = xec.a;
                        byteBuffer.put(c);
                        eh7Var.d();
                        ch7 a2 = k.a(eh7Var);
                        if (a2 != null) {
                            K(a2, arrayList);
                        }
                        i++;
                    }
                }
                arrayList.add(ah7VarArr[i]);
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
        yye.p(z);
        if (this.T != -9223372036854775807L) {
            z2 = true;
        }
        yye.p(z2);
        return j - this.T;
    }

    public final void M(ch7 ch7Var) {
        w64 w64Var = this.L;
        b74 b74Var = w64Var.a;
        ru6 ru6Var = b74Var.o0;
        h96 h96Var = b74Var.m;
        pu6 a = ru6Var.a();
        int i = 0;
        while (true) {
            ah7[] ah7VarArr = ch7Var.a;
            if (i >= ah7VarArr.length) {
                break;
            }
            ah7VarArr[i].b(a);
            i++;
        }
        b74Var.o0 = new ru6(a);
        ru6 S0 = b74Var.S0();
        if (!S0.equals(b74Var.Q)) {
            b74Var.Q = S0;
            h96Var.c(14, new ou3(w64Var, (byte) 12));
        }
        h96Var.c(28, new ou3(ch7Var, (byte) 13));
        h96Var.b();
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((ch7) message.obj);
            return true;
        }
        wtb.g();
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
    public final void y(ip4[] ip4VarArr, long j, long j2, z07 z07Var) {
        this.O = this.K.k(ip4VarArr[0]);
        ch7 ch7Var = this.S;
        if (ch7Var != null) {
            long j3 = ch7Var.b;
            long j4 = (this.T + j3) - j2;
            if (j3 != j4) {
                ch7Var = new ch7(j4, ch7Var.a);
            }
            this.S = ch7Var;
        }
        this.T = j2;
    }
}
