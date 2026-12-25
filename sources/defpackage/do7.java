package defpackage;

import org.telegram.tgnet.TLRPC;
public final class do7 implements js7 {
    public final cq7 a;
    public final long b;
    public final int c;
    public final boolean d;
    public final TLRPC.InputPeer e;
    public final long f;

    public do7(cq7 cq7Var, long j, int i, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.a = cq7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = inputPeer;
        this.f = j2;
    }

    @Override
    public final void a(int i) {
        cq7 cq7Var = this.a;
        long e = cq7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            cq7Var.J1().b();
        }
        cq7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        cq7Var.H(1);
    }
}
