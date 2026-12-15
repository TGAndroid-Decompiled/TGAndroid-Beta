package defpackage;

import org.telegram.tgnet.TLRPC;
public final class oh7 implements vl7 {
    public final oj7 a;
    public final long b;
    public final int c;
    public final boolean d;
    public final TLRPC.InputPeer e;
    public final long f;

    public oh7(oj7 oj7Var, long j, int i, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.a = oj7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = inputPeer;
        this.f = j2;
    }

    @Override
    public final void a(int i) {
        oj7 oj7Var = this.a;
        long e = oj7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            oj7Var.F1().b();
        }
        oj7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        oj7Var.H(1);
    }
}
