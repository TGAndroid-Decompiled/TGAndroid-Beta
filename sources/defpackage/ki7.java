package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class ki7 extends vg0 implements Handler.Callback {
    public final o8f K;
    public final y64 L;
    public final Handler M;
    public final hi7 N;
    public q3f O;
    public boolean P;
    public boolean Q;
    public long R;
    public fi7 S;
    public long T;

    public ki7(y64 y64Var, Looper looper) {
        super(5);
        Handler handler;
        o8f o8fVar = o8f.d;
        this.L = y64Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = egc.a;
            handler = new Handler(looper, this);
        }
        this.M = handler;
        this.K = o8fVar;
        this.N = new hi7();
        this.T = -9223372036854775807L;
    }

    @Override
    public final void B(long r12, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ki7.B(long, long):void");
    }

    @Override
    public final int G(np4 np4Var) {
        int i;
        if (this.K.o(np4Var)) {
            if (np4Var.X == 0) {
                i = 4;
            } else {
                i = 2;
            }
            return uv6.a(i, 0, 0, 0);
        }
        return uv6.a(0, 0, 0, 0);
    }

    public final void K(fi7 fi7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            di7[] di7VarArr = fi7Var.a;
            if (i < di7VarArr.length) {
                np4 a = di7VarArr[i].a();
                if (a != null) {
                    o8f o8fVar = this.K;
                    if (o8fVar.o(a)) {
                        q3f l = o8fVar.l(a);
                        byte[] c = di7VarArr[i].c();
                        c.getClass();
                        hi7 hi7Var = this.N;
                        hi7Var.clear();
                        hi7Var.c(c.length);
                        ByteBuffer byteBuffer = hi7Var.c;
                        String str = egc.a;
                        byteBuffer.put(c);
                        hi7Var.d();
                        fi7 a2 = l.a(hi7Var);
                        if (a2 != null) {
                            K(a2, arrayList);
                        }
                        i++;
                    }
                }
                arrayList.add(di7VarArr[i]);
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
        u0f.p(z);
        if (this.T != -9223372036854775807L) {
            z2 = true;
        }
        u0f.p(z2);
        return j - this.T;
    }

    public final void M(fi7 fi7Var) {
        y64 y64Var = this.L;
        d74 d74Var = y64Var.a;
        tv6 tv6Var = d74Var.o0;
        ka6 ka6Var = d74Var.m;
        rv6 a = tv6Var.a();
        int i = 0;
        while (true) {
            di7[] di7VarArr = fi7Var.a;
            if (i >= di7VarArr.length) {
                break;
            }
            di7VarArr[i].b(a);
            i++;
        }
        d74Var.o0 = new tv6(a);
        tv6 S0 = d74Var.S0();
        if (!S0.equals(d74Var.Q)) {
            d74Var.Q = S0;
            ka6Var.c(14, new yu3(y64Var, (byte) 11));
        }
        ka6Var.c(28, new yu3(fi7Var, (byte) 12));
        ka6Var.b();
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((fi7) message.obj);
            return true;
        }
        llb.c();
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
    public final void y(np4[] np4VarArr, long j, long j2, a27 a27Var) {
        this.O = this.K.l(np4VarArr[0]);
        fi7 fi7Var = this.S;
        if (fi7Var != null) {
            long j3 = fi7Var.b;
            long j4 = (this.T + j3) - j2;
            if (j3 != j4) {
                fi7Var = new fi7(j4, fi7Var.a);
            }
            this.S = fi7Var;
        }
        this.T = j2;
    }
}
