package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class cm7 extends di0 implements Handler.Callback {
    public final edf K;
    public final w84 L;
    public final Handler M;
    public final zl7 N;
    public l8f O;
    public boolean P;
    public boolean Q;
    public long R;
    public xl7 S;
    public long T;

    public cm7(w84 w84Var, Looper looper) {
        super(5);
        Handler handler;
        edf edfVar = edf.d;
        this.L = w84Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = wkc.a;
            handler = new Handler(looper, this);
        }
        this.M = handler;
        this.K = edfVar;
        this.N = new zl7();
        this.T = -9223372036854775807L;
    }

    @Override
    public final void B(long r12, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cm7.B(long, long):void");
    }

    @Override
    public final int G(ur4 ur4Var) {
        int i;
        if (this.K.n(ur4Var)) {
            if (ur4Var.X == 0) {
                i = 4;
            } else {
                i = 2;
            }
            return j07.a(i, 0, 0, 0);
        }
        return j07.a(0, 0, 0, 0);
    }

    public final void K(xl7 xl7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            vl7[] vl7VarArr = xl7Var.a;
            if (i < vl7VarArr.length) {
                ur4 a = vl7VarArr[i].a();
                if (a != null) {
                    edf edfVar = this.K;
                    if (edfVar.n(a)) {
                        l8f j = edfVar.j(a);
                        byte[] c = vl7VarArr[i].c();
                        c.getClass();
                        zl7 zl7Var = this.N;
                        zl7Var.clear();
                        zl7Var.b(c.length);
                        ByteBuffer byteBuffer = zl7Var.c;
                        String str = wkc.a;
                        byteBuffer.put(c);
                        zl7Var.c();
                        xl7 a2 = j.a(zl7Var);
                        if (a2 != null) {
                            K(a2, arrayList);
                        }
                        i++;
                    }
                }
                arrayList.add(vl7VarArr[i]);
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
        p5f.p(z);
        if (this.T != -9223372036854775807L) {
            z2 = true;
        }
        p5f.p(z2);
        return j - this.T;
    }

    public final void M(xl7 xl7Var) {
        w84 w84Var = this.L;
        b94 b94Var = w84Var.a;
        gz6 gz6Var = b94Var.o0;
        xd6 xd6Var = b94Var.m;
        ez6 a = gz6Var.a();
        int i = 0;
        while (true) {
            vl7[] vl7VarArr = xl7Var.a;
            if (i >= vl7VarArr.length) {
                break;
            }
            vl7VarArr[i].b(a);
            i++;
        }
        b94Var.o0 = new gz6(a);
        gz6 S0 = b94Var.S0();
        if (!S0.equals(b94Var.Q)) {
            b94Var.Q = S0;
            xd6Var.c(14, new nw3(w84Var, (byte) 13));
        }
        xd6Var.c(28, new nw3(xl7Var, (byte) 14));
        xd6Var.b();
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((xl7) message.obj);
            return true;
        }
        bqb.b();
        return false;
    }

    @Override
    public final String i() {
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
    public final void y(ur4[] ur4VarArr, long j, long j2, n57 n57Var) {
        this.O = this.K.j(ur4VarArr[0]);
        xl7 xl7Var = this.S;
        if (xl7Var != null) {
            long j3 = xl7Var.b;
            long j4 = (this.T + j3) - j2;
            if (j3 != j4) {
                xl7Var = new xl7(j4, xl7Var.a);
            }
            this.S = xl7Var;
        }
        this.T = j2;
    }
}
