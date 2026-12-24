package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class un7 extends ei0 implements Handler.Callback {
    public final lif K;
    public final j94 L;
    public final Handler M;
    public final rn7 N;
    public rdf O;
    public boolean P;
    public boolean Q;
    public long R;
    public pn7 S;
    public long T;

    public un7(j94 j94Var, Looper looper) {
        super(5);
        Handler handler;
        lif lifVar = lif.d;
        this.L = j94Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = spc.a;
            handler = new Handler(looper, this);
        }
        this.M = handler;
        this.K = lifVar;
        this.N = new rn7();
        this.T = -9223372036854775807L;
    }

    @Override
    public final void B(long r12, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.un7.B(long, long):void");
    }

    @Override
    public final int G(is4 is4Var) {
        int i;
        if (this.K.j(is4Var)) {
            if (is4Var.X == 0) {
                i = 4;
            } else {
                i = 2;
            }
            return j47.a(i, 0, 0, 0);
        }
        return j47.a(0, 0, 0, 0);
    }

    public final void K(pn7 pn7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            nn7[] nn7VarArr = pn7Var.a;
            if (i < nn7VarArr.length) {
                is4 a = nn7VarArr[i].a();
                if (a != null) {
                    lif lifVar = this.K;
                    if (lifVar.j(a)) {
                        rdf c = lifVar.c(a);
                        byte[] c2 = nn7VarArr[i].c();
                        c2.getClass();
                        rn7 rn7Var = this.N;
                        rn7Var.clear();
                        rn7Var.c(c2.length);
                        ByteBuffer byteBuffer = rn7Var.c;
                        String str = spc.a;
                        byteBuffer.put(c2);
                        rn7Var.d();
                        pn7 a2 = c.a(rn7Var);
                        if (a2 != null) {
                            K(a2, arrayList);
                        }
                        i++;
                    }
                }
                arrayList.add(nn7VarArr[i]);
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
        vaf.p(z);
        if (this.T != -9223372036854775807L) {
            z2 = true;
        }
        vaf.p(z2);
        return j - this.T;
    }

    public final void M(pn7 pn7Var) {
        j94 j94Var = this.L;
        o94 o94Var = j94Var.a;
        x07 x07Var = o94Var.o0;
        jf6 jf6Var = o94Var.m;
        v07 a = x07Var.a();
        int i = 0;
        while (true) {
            nn7[] nn7VarArr = pn7Var.a;
            if (i >= nn7VarArr.length) {
                break;
            }
            nn7VarArr[i].b(a);
            i++;
        }
        o94Var.o0 = new x07(a);
        x07 S0 = o94Var.S0();
        if (!S0.equals(o94Var.Q)) {
            o94Var.Q = S0;
            jf6Var.c(14, new dx3(j94Var, (byte) 13));
        }
        jf6Var.c(28, new dx3(pn7Var, (byte) 14));
        jf6Var.b();
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((pn7) message.obj);
            return true;
        }
        cub.a();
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
    public final void y(is4[] is4VarArr, long j, long j2, f77 f77Var) {
        this.O = this.K.c(is4VarArr[0]);
        pn7 pn7Var = this.S;
        if (pn7Var != null) {
            long j3 = pn7Var.b;
            long j4 = (this.T + j3) - j2;
            if (j3 != j4) {
                pn7Var = new pn7(j4, pn7Var.a);
            }
            this.S = pn7Var;
        }
        this.T = j2;
    }
}
