package defpackage;

import org.telegram.tgnet.TLRPC;
public final class bd7 implements hh7 {
    public final ye7 a;
    public final long b;
    public final int c;
    public final boolean d;
    public final TLRPC.InputPeer e;
    public final long f;

    public bd7(ye7 ye7Var, long j, int i, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.a = ye7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = inputPeer;
        this.f = j2;
    }

    @Override
    public final void a(int i) {
        ye7 ye7Var = this.a;
        long e = ye7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            ye7Var.G1().b();
        }
        ye7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        ye7Var.H(1);
    }
}
