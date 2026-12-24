package defpackage;

import org.telegram.tgnet.TLRPC;
public final class qo7 implements xs7 {
    public final pq7 a;
    public final long b;
    public final int c;
    public final boolean d;
    public final TLRPC.InputPeer e;
    public final long f;

    public qo7(pq7 pq7Var, long j, int i, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.a = pq7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = inputPeer;
        this.f = j2;
    }

    @Override
    public final void a(int i) {
        pq7 pq7Var = this.a;
        long e = pq7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            pq7Var.I1().b();
        }
        pq7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        pq7Var.H(1);
    }
}
