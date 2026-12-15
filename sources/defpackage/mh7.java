package defpackage;

import org.telegram.tgnet.TLRPC;
public final class mh7 implements tl7 {
    public final mj7 a;
    public final long b;
    public final int c;
    public final boolean d;
    public final TLRPC.InputPeer e;
    public final long f;

    public mh7(mj7 mj7Var, long j, int i, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.a = mj7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = inputPeer;
        this.f = j2;
    }

    @Override
    public final void a(int i) {
        mj7 mj7Var = this.a;
        long e = mj7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            mj7Var.F1().b();
        }
        mj7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        mj7Var.H(1);
    }
}
