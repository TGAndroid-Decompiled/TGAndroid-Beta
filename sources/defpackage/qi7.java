package defpackage;

import org.telegram.tgnet.TLRPC;
public final class qi7 implements xm7 {
    public final pk7 a;
    public final long b;
    public final int c;
    public final boolean d;
    public final TLRPC.InputPeer e;
    public final long f;

    public qi7(pk7 pk7Var, long j, int i, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.a = pk7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = inputPeer;
        this.f = j2;
    }

    @Override
    public final void a(int i) {
        pk7 pk7Var = this.a;
        long e = pk7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            pk7Var.H1().b();
        }
        pk7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        pk7Var.H(1);
    }
}
