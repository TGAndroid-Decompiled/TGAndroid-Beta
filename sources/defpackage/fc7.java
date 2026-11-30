package defpackage;

import org.telegram.tgnet.TLRPC;
public final class fc7 implements lg7 {
    public final ce7 a;
    public final long b;
    public final int c;
    public final boolean d;
    public final TLRPC.InputPeer e;
    public final long f;

    public fc7(ce7 ce7Var, long j, int i, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.a = ce7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = inputPeer;
        this.f = j2;
    }

    @Override
    public final void a(int i) {
        ce7 ce7Var = this.a;
        long e = ce7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            ce7Var.F1().b();
        }
        ce7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        ce7Var.H(1);
    }
}
