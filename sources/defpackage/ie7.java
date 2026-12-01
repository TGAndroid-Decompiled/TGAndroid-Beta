package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ie7 implements oi7 {
    public final fg7 a;
    public final long b;
    public final int c;
    public final boolean d;
    public final TLRPC.InputPeer e;
    public final long f;

    public ie7(fg7 fg7Var, long j, int i, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.a = fg7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = inputPeer;
        this.f = j2;
    }

    @Override
    public final void a(int i) {
        fg7 fg7Var = this.a;
        long e = fg7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            fg7Var.F1().b();
        }
        fg7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        fg7Var.H(1);
    }
}
