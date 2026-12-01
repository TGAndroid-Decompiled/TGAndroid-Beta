package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class kj7 extends fh0 implements Handler.Callback {
    public final n9f K;
    public final t74 L;
    public final Handler M;
    public final hj7 N;
    public r4f O;
    public boolean P;
    public boolean Q;
    public long R;
    public fj7 S;
    public long T;

    public kj7(t74 t74Var, Looper looper) {
        super(5);
        Handler handler;
        n9f n9fVar = n9f.d;
        this.L = t74Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = ghc.a;
            handler = new Handler(looper, this);
        }
        this.M = handler;
        this.K = n9fVar;
        this.N = new hj7();
        this.T = -9223372036854775807L;
    }

    @Override
    public final void B(long r12, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kj7.B(long, long):void");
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

    public final void K(fj7 fj7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            dj7[] dj7VarArr = fj7Var.a;
            if (i < dj7VarArr.length) {
                jq4 a = dj7VarArr[i].a();
                if (a != null) {
                    n9f n9fVar = this.K;
                    if (n9fVar.o(a)) {
                        r4f k = n9fVar.k(a);
                        byte[] c = dj7VarArr[i].c();
                        c.getClass();
                        hj7 hj7Var = this.N;
                        hj7Var.clear();
                        hj7Var.b(c.length);
                        ByteBuffer byteBuffer = hj7Var.c;
                        String str = ghc.a;
                        byteBuffer.put(c);
                        hj7Var.c();
                        fj7 a2 = k.a(hj7Var);
                        if (a2 != null) {
                            K(a2, arrayList);
                        }
                        i++;
                    }
                }
                arrayList.add(dj7VarArr[i]);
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
        u1f.p(z);
        if (this.T != -9223372036854775807L) {
            z2 = true;
        }
        u1f.p(z2);
        return j - this.T;
    }

    public final void M(fj7 fj7Var) {
        t74 t74Var = this.L;
        y74 y74Var = t74Var.a;
        qw6 qw6Var = y74Var.o0;
        ib6 ib6Var = y74Var.m;
        ow6 a = qw6Var.a();
        int i = 0;
        while (true) {
            dj7[] dj7VarArr = fj7Var.a;
            if (i >= dj7VarArr.length) {
                break;
            }
            dj7VarArr[i].b(a);
            i++;
        }
        y74Var.o0 = new qw6(a);
        qw6 S0 = y74Var.S0();
        if (!S0.equals(y74Var.Q)) {
            y74Var.Q = S0;
            ib6Var.c(14, new ov3(t74Var, (byte) 12));
        }
        ib6Var.c(28, new ov3(fj7Var, (byte) 13));
        ib6Var.b();
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((fj7) message.obj);
            return true;
        }
        nmb.c();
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
        fj7 fj7Var = this.S;
        if (fj7Var != null) {
            long j3 = fj7Var.b;
            long j4 = (this.T + j3) - j2;
            if (j3 != j4) {
                fj7Var = new fj7(j4, fj7Var.a);
            }
            this.S = fj7Var;
        }
        this.T = j2;
    }
}
