package defpackage;

import org.telegram.tgnet.TLRPC;
public final class hd7 implements oh7 {
    public final ef7 a;
    public final long b;
    public final int c;
    public final boolean d;
    public final TLRPC.InputPeer e;
    public final long f;

    public hd7(ef7 ef7Var, long j, int i, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.a = ef7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = inputPeer;
        this.f = j2;
    }

    @Override
    public final void a(int i) {
        ef7 ef7Var = this.a;
        long e = ef7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            ef7Var.F1().b();
        }
        ef7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        ef7Var.H(1);
    }
}
