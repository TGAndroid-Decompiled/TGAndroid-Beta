package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class mm7 extends ei0 implements Handler.Callback {
    public final oef K;
    public final j94 L;
    public final Handler M;
    public final jm7 N;
    public y9f O;
    public boolean P;
    public boolean Q;
    public long R;
    public hm7 S;
    public long T;

    public mm7(j94 j94Var, Looper looper) {
        super(5);
        Handler handler;
        oef oefVar = oef.d;
        this.L = j94Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = gmc.a;
            handler = new Handler(looper, this);
        }
        this.M = handler;
        this.K = oefVar;
        this.N = new jm7();
        this.T = -9223372036854775807L;
    }

    @Override
    public final void B(long r12, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mm7.B(long, long):void");
    }

    @Override
    public final int G(fs4 fs4Var) {
        int i;
        if (this.K.k(fs4Var)) {
            if (fs4Var.X == 0) {
                i = 4;
            } else {
                i = 2;
            }
            return a37.a(i, 0, 0, 0);
        }
        return a37.a(0, 0, 0, 0);
    }

    public final void K(hm7 hm7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            fm7[] fm7VarArr = hm7Var.a;
            if (i < fm7VarArr.length) {
                fs4 a = fm7VarArr[i].a();
                if (a != null) {
                    oef oefVar = this.K;
                    if (oefVar.k(a)) {
                        y9f g = oefVar.g(a);
                        byte[] c = fm7VarArr[i].c();
                        c.getClass();
                        jm7 jm7Var = this.N;
                        jm7Var.clear();
                        jm7Var.c(c.length);
                        ByteBuffer byteBuffer = jm7Var.c;
                        String str = gmc.a;
                        byteBuffer.put(c);
                        jm7Var.e();
                        hm7 a2 = g.a(jm7Var);
                        if (a2 != null) {
                            K(a2, arrayList);
                        }
                        i++;
                    }
                }
                arrayList.add(fm7VarArr[i]);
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
        a7f.p(z);
        if (this.T != -9223372036854775807L) {
            z2 = true;
        }
        a7f.p(z2);
        return j - this.T;
    }

    public final void M(hm7 hm7Var) {
        j94 j94Var = this.L;
        o94 o94Var = j94Var.a;
        pz6 pz6Var = o94Var.o0;
        se6 se6Var = o94Var.m;
        nz6 a = pz6Var.a();
        int i = 0;
        while (true) {
            fm7[] fm7VarArr = hm7Var.a;
            if (i >= fm7VarArr.length) {
                break;
            }
            fm7VarArr[i].b(a);
            i++;
        }
        o94Var.o0 = new pz6(a);
        pz6 S0 = o94Var.S0();
        if (!S0.equals(o94Var.Q)) {
            o94Var.Q = S0;
            se6Var.c(14, new ex3(j94Var, (byte) 12));
        }
        se6Var.c(28, new ex3(hm7Var, (byte) 13));
        se6Var.b();
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((hm7) message.obj);
            return true;
        }
        irb.a();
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
    public final void y(fs4[] fs4VarArr, long j, long j2, w57 w57Var) {
        this.O = this.K.g(fs4VarArr[0]);
        hm7 hm7Var = this.S;
        if (hm7Var != null) {
            long j3 = hm7Var.b;
            long j4 = (this.T + j3) - j2;
            if (j3 != j4) {
                hm7Var = new hm7(j4, hm7Var.a);
            }
            this.S = hm7Var;
        }
        this.T = j2;
    }
}
