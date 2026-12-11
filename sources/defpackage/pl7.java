package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class pl7 extends ei0 implements Handler.Callback {
    public final wcf K;
    public final v84 L;
    public final Handler M;
    public final ml7 N;
    public c8f O;
    public boolean P;
    public boolean Q;
    public long R;
    public kl7 S;
    public long T;

    public pl7(v84 v84Var, Looper looper) {
        super(5);
        Handler handler;
        wcf wcfVar = wcf.d;
        this.L = v84Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = nkc.a;
            handler = new Handler(looper, this);
        }
        this.M = handler;
        this.K = wcfVar;
        this.N = new ml7();
        this.T = -9223372036854775807L;
    }

    @Override
    public final void B(long r12, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pl7.B(long, long):void");
    }

    @Override
    public final int G(sr4 sr4Var) {
        int i;
        if (this.K.m(sr4Var)) {
            if (sr4Var.X == 0) {
                i = 4;
            } else {
                i = 2;
            }
            return xz6.a(i, 0, 0, 0);
        }
        return xz6.a(0, 0, 0, 0);
    }

    public final void K(kl7 kl7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            il7[] il7VarArr = kl7Var.a;
            if (i < il7VarArr.length) {
                sr4 a = il7VarArr[i].a();
                if (a != null) {
                    wcf wcfVar = this.K;
                    if (wcfVar.m(a)) {
                        c8f c = wcfVar.c(a);
                        byte[] c2 = il7VarArr[i].c();
                        c2.getClass();
                        ml7 ml7Var = this.N;
                        ml7Var.clear();
                        ml7Var.b(c2.length);
                        ByteBuffer byteBuffer = ml7Var.c;
                        String str = nkc.a;
                        byteBuffer.put(c2);
                        ml7Var.c();
                        kl7 a2 = c.a(ml7Var);
                        if (a2 != null) {
                            K(a2, arrayList);
                        }
                        i++;
                    }
                }
                arrayList.add(il7VarArr[i]);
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
        g5f.p(z);
        if (this.T != -9223372036854775807L) {
            z2 = true;
        }
        g5f.p(z2);
        return j - this.T;
    }

    public final void M(kl7 kl7Var) {
        v84 v84Var = this.L;
        a94 a94Var = v84Var.a;
        uy6 uy6Var = a94Var.o0;
        wd6 wd6Var = a94Var.m;
        sy6 a = uy6Var.a();
        int i = 0;
        while (true) {
            il7[] il7VarArr = kl7Var.a;
            if (i >= il7VarArr.length) {
                break;
            }
            il7VarArr[i].b(a);
            i++;
        }
        a94Var.o0 = new uy6(a);
        uy6 S0 = a94Var.S0();
        if (!S0.equals(a94Var.Q)) {
            a94Var.Q = S0;
            wd6Var.c(14, new lw3(v84Var, (byte) 13));
        }
        wd6Var.c(28, new lw3(kl7Var, (byte) 14));
        wd6Var.b();
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((kl7) message.obj);
            return true;
        }
        xpb.b();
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
    public final void y(sr4[] sr4VarArr, long j, long j2, b57 b57Var) {
        this.O = this.K.c(sr4VarArr[0]);
        kl7 kl7Var = this.S;
        if (kl7Var != null) {
            long j3 = kl7Var.b;
            long j4 = (this.T + j3) - j2;
            if (j3 != j4) {
                kl7Var = new kl7(j4, kl7Var.a);
            }
            this.S = kl7Var;
        }
        this.T = j2;
    }
}
