package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class lj7 extends fh0 implements Handler.Callback {
    public final r9f K;
    public final t74 L;
    public final Handler M;
    public final ij7 N;
    public v4f O;
    public boolean P;
    public boolean Q;
    public long R;
    public gj7 S;
    public long T;

    public lj7(t74 t74Var, Looper looper) {
        super(5);
        Handler handler;
        r9f r9fVar = r9f.d;
        this.L = t74Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = mhc.a;
            handler = new Handler(looper, this);
        }
        this.M = handler;
        this.K = r9fVar;
        this.N = new ij7();
        this.T = -9223372036854775807L;
    }

    @Override
    public final void B(long r12, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lj7.B(long, long):void");
    }

    @Override
    public final int G(jq4 jq4Var) {
        int i;
        if (this.K.o(jq4Var)) {
            if (jq4Var.X == 0) {
                i = 4;
            } else {
                i = 2;
            }
            return rw6.a(i, 0, 0, 0);
        }
        return rw6.a(0, 0, 0, 0);
    }

    public final void K(gj7 gj7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            ej7[] ej7VarArr = gj7Var.a;
            if (i < ej7VarArr.length) {
                jq4 a = ej7VarArr[i].a();
                if (a != null) {
                    r9f r9fVar = this.K;
                    if (r9fVar.o(a)) {
                        v4f k = r9fVar.k(a);
                        byte[] c = ej7VarArr[i].c();
                        c.getClass();
                        ij7 ij7Var = this.N;
                        ij7Var.clear();
                        ij7Var.b(c.length);
                        ByteBuffer byteBuffer = ij7Var.c;
                        String str = mhc.a;
                        byteBuffer.put(c);
                        ij7Var.c();
                        gj7 a2 = k.a(ij7Var);
                        if (a2 != null) {
                            K(a2, arrayList);
                        }
                        i++;
                    }
                }
                arrayList.add(ej7VarArr[i]);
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
        y1f.p(z);
        if (this.T != -9223372036854775807L) {
            z2 = true;
        }
        y1f.p(z2);
        return j - this.T;
    }

    public final void M(gj7 gj7Var) {
        t74 t74Var = this.L;
        y74 y74Var = t74Var.a;
        qw6 qw6Var = y74Var.o0;
        ib6 ib6Var = y74Var.m;
        ow6 a = qw6Var.a();
        int i = 0;
        while (true) {
            ej7[] ej7VarArr = gj7Var.a;
            if (i >= ej7VarArr.length) {
                break;
            }
            ej7VarArr[i].b(a);
            i++;
        }
        y74Var.o0 = new qw6(a);
        qw6 S0 = y74Var.S0();
        if (!S0.equals(y74Var.Q)) {
            y74Var.Q = S0;
            ib6Var.c(14, new ov3(t74Var, (byte) 12));
        }
        ib6Var.c(28, new ov3(gj7Var, (byte) 13));
        ib6Var.b();
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((gj7) message.obj);
            return true;
        }
        rmb.c();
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
    public final void y(jq4[] jq4VarArr, long j, long j2, y27 y27Var) {
        this.O = this.K.k(jq4VarArr[0]);
        gj7 gj7Var = this.S;
        if (gj7Var != null) {
            long j3 = gj7Var.b;
            long j4 = (this.T + j3) - j2;
            if (j3 != j4) {
                gj7Var = new gj7(j4, gj7Var.a);
            }
            this.S = gj7Var;
        }
        this.T = j2;
    }
}
