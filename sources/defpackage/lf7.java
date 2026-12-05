package defpackage;

import org.telegram.tgnet.TLRPC;
public final class lf7 implements tj7 {
    public final kh7 a;
    public final long b;
    public final int c;
    public final boolean d;
    public final TLRPC.InputPeer e;
    public final long f;

    public lf7(kh7 kh7Var, long j, int i, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.a = kh7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = inputPeer;
        this.f = j2;
    }

    @Override
    public final void a(int i) {
        kh7 kh7Var = this.a;
        long e = kh7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            kh7Var.F1().b();
        }
        kh7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        kh7Var.H(1);
    }
}
