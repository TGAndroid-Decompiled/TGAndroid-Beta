package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class pm7 extends ei0 implements Handler.Callback {
    public final yef K;
    public final l94 L;
    public final Handler M;
    public final mm7 N;
    public iaf O;
    public boolean P;
    public boolean Q;
    public long R;
    public km7 S;
    public long T;

    public pm7(l94 l94Var, Looper looper) {
        super(5);
        Handler handler;
        yef yefVar = yef.d;
        this.L = l94Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = nmc.a;
            handler = new Handler(looper, this);
        }
        this.M = handler;
        this.K = yefVar;
        this.N = new mm7();
        this.T = -9223372036854775807L;
    }

    @Override
    public final void B(long r12, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pm7.B(long, long):void");
    }

    @Override
    public final int G(hs4 hs4Var) {
        int i;
        if (this.K.k(hs4Var)) {
            if (hs4Var.X == 0) {
                i = 4;
            } else {
                i = 2;
            }
            return d37.a(i, 0, 0, 0);
        }
        return d37.a(0, 0, 0, 0);
    }

    public final void K(km7 km7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            im7[] im7VarArr = km7Var.a;
            if (i < im7VarArr.length) {
                hs4 a = im7VarArr[i].a();
                if (a != null) {
                    yef yefVar = this.K;
                    if (yefVar.k(a)) {
                        iaf g = yefVar.g(a);
                        byte[] c = im7VarArr[i].c();
                        c.getClass();
                        mm7 mm7Var = this.N;
                        mm7Var.clear();
                        mm7Var.c(c.length);
                        ByteBuffer byteBuffer = mm7Var.c;
                        String str = nmc.a;
                        byteBuffer.put(c);
                        mm7Var.e();
                        km7 a2 = g.a(mm7Var);
                        if (a2 != null) {
                            K(a2, arrayList);
                        }
                        i++;
                    }
                }
                arrayList.add(im7VarArr[i]);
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
        k7f.p(z);
        if (this.T != -9223372036854775807L) {
            z2 = true;
        }
        k7f.p(z2);
        return j - this.T;
    }

    public final void M(km7 km7Var) {
        l94 l94Var = this.L;
        q94 q94Var = l94Var.a;
        sz6 sz6Var = q94Var.o0;
        ue6 ue6Var = q94Var.m;
        qz6 a = sz6Var.a();
        int i = 0;
        while (true) {
            im7[] im7VarArr = km7Var.a;
            if (i >= im7VarArr.length) {
                break;
            }
            im7VarArr[i].b(a);
            i++;
        }
        q94Var.o0 = new sz6(a);
        sz6 S0 = q94Var.S0();
        if (!S0.equals(q94Var.Q)) {
            q94Var.Q = S0;
            ue6Var.c(14, new gx3(l94Var, (byte) 12));
        }
        ue6Var.c(28, new gx3(km7Var, (byte) 13));
        ue6Var.b();
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((km7) message.obj);
            return true;
        }
        prb.a();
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
    public final void y(hs4[] hs4VarArr, long j, long j2, z57 z57Var) {
        this.O = this.K.g(hs4VarArr[0]);
        km7 km7Var = this.S;
        if (km7Var != null) {
            long j3 = km7Var.b;
            long j4 = (this.T + j3) - j2;
            if (j3 != j4) {
                km7Var = new km7(j4, km7Var.a);
            }
            this.S = km7Var;
        }
        this.T = j2;
    }
}
