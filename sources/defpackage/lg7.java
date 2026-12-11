package defpackage;

import org.telegram.tgnet.TLRPC;
public final class lg7 implements sk7 {
    public final li7 a;
    public final long b;
    public final int c;
    public final boolean d;
    public final TLRPC.InputPeer e;
    public final long f;

    public lg7(li7 li7Var, long j, int i, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.a = li7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = inputPeer;
        this.f = j2;
    }

    @Override
    public final void a(int i) {
        li7 li7Var = this.a;
        long e = li7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            li7Var.F1().b();
        }
        li7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        li7Var.H(1);
    }
}
