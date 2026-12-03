package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class ek7 extends sh0 implements Handler.Callback {
    public final qaf K;
    public final o84 L;
    public final Handler M;
    public final bk7 N;
    public s5f O;
    public boolean P;
    public boolean Q;
    public long R;
    public zj7 S;
    public long T;

    public ek7(o84 o84Var, Looper looper) {
        super(5);
        Handler handler;
        qaf qafVar = qaf.d;
        this.L = o84Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = gic.a;
            handler = new Handler(looper, this);
        }
        this.M = handler;
        this.K = qafVar;
        this.N = new bk7();
        this.T = -9223372036854775807L;
    }

    @Override
    public final void B(long r12, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ek7.B(long, long):void");
    }

    @Override
    public final int G(cr4 cr4Var) {
        int i;
        if (this.K.m(cr4Var)) {
            if (cr4Var.X == 0) {
                i = 4;
            } else {
                i = 2;
            }
            return my6.a(i, 0, 0, 0);
        }
        return my6.a(0, 0, 0, 0);
    }

    public final void K(zj7 zj7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            xj7[] xj7VarArr = zj7Var.a;
            if (i < xj7VarArr.length) {
                cr4 a = xj7VarArr[i].a();
                if (a != null) {
                    qaf qafVar = this.K;
                    if (qafVar.m(a)) {
                        s5f j = qafVar.j(a);
                        byte[] c = xj7VarArr[i].c();
                        c.getClass();
                        bk7 bk7Var = this.N;
                        bk7Var.clear();
                        bk7Var.c(c.length);
                        ByteBuffer byteBuffer = bk7Var.c;
                        String str = gic.a;
                        byteBuffer.put(c);
                        bk7Var.e();
                        zj7 a2 = j.a(bk7Var);
                        if (a2 != null) {
                            K(a2, arrayList);
                        }
                        i++;
                    }
                }
                arrayList.add(xj7VarArr[i]);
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
        v2f.p(z);
        if (this.T != -9223372036854775807L) {
            z2 = true;
        }
        v2f.p(z2);
        return j - this.T;
    }

    public final void M(zj7 zj7Var) {
        o84 o84Var = this.L;
        t84 t84Var = o84Var.a;
        jx6 jx6Var = t84Var.o0;
        bc6 bc6Var = t84Var.m;
        hx6 a = jx6Var.a();
        int i = 0;
        while (true) {
            xj7[] xj7VarArr = zj7Var.a;
            if (i >= xj7VarArr.length) {
                break;
            }
            xj7VarArr[i].b(a);
            i++;
        }
        t84Var.o0 = new jx6(a);
        jx6 S0 = t84Var.S0();
        if (!S0.equals(t84Var.Q)) {
            t84Var.Q = S0;
            bc6Var.c(14, new iw3(o84Var, (byte) 12));
        }
        bc6Var.c(28, new iw3(zj7Var, (byte) 13));
        bc6Var.b();
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((zj7) message.obj);
            return true;
        }
        jnb.c();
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
    public final void y(cr4[] cr4VarArr, long j, long j2, r37 r37Var) {
        this.O = this.K.j(cr4VarArr[0]);
        zj7 zj7Var = this.S;
        if (zj7Var != null) {
            long j3 = zj7Var.b;
            long j4 = (this.T + j3) - j2;
            if (j3 != j4) {
                zj7Var = new zj7(j4, zj7Var.a);
            }
            this.S = zj7Var;
        }
        this.T = j2;
    }
}
