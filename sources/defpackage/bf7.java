package defpackage;

import org.telegram.tgnet.TLRPC;
public final class bf7 implements ij7 {
    public final zg7 a;
    public final long b;
    public final int c;
    public final boolean d;
    public final TLRPC.InputPeer e;
    public final long f;

    public bf7(zg7 zg7Var, long j, int i, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.a = zg7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = inputPeer;
        this.f = j2;
    }

    @Override
    public final void a(int i) {
        zg7 zg7Var = this.a;
        long e = zg7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            zg7Var.F1().b();
        }
        zg7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        zg7Var.H(1);
    }
}
