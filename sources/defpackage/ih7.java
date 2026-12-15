package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ih7 implements pl7 {
    public final ij7 a;
    public final long b;
    public final int c;
    public final boolean d;
    public final TLRPC.InputPeer e;
    public final long f;

    public ih7(ij7 ij7Var, long j, int i, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.a = ij7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = inputPeer;
        this.f = j2;
    }

    @Override
    public final void a(int i) {
        ij7 ij7Var = this.a;
        long e = ij7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            ij7Var.F1().b();
        }
        ij7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        ij7Var.H(1);
    }
}
