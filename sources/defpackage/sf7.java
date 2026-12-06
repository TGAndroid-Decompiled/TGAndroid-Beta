package defpackage;

import org.telegram.tgnet.TLRPC;
public final class sf7 implements zj7 {
    public final qh7 a;
    public final long b;
    public final int c;
    public final boolean d;
    public final TLRPC.InputPeer e;
    public final long f;

    public sf7(qh7 qh7Var, long j, int i, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.a = qh7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = inputPeer;
        this.f = j2;
    }

    @Override
    public final void a(int i) {
        qh7 qh7Var = this.a;
        long e = qh7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            qh7Var.F1().b();
        }
        qh7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        qh7Var.H(1);
    }
}
