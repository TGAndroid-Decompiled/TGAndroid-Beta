package defpackage;

import org.telegram.tgnet.TLRPC;
public final class af7 implements hj7 {
    public final yg7 a;
    public final long b;
    public final int c;
    public final boolean d;
    public final TLRPC.InputPeer e;
    public final long f;

    public af7(yg7 yg7Var, long j, int i, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.a = yg7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = inputPeer;
        this.f = j2;
    }

    @Override
    public final void a(int i) {
        yg7 yg7Var = this.a;
        long e = yg7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            yg7Var.F1().b();
        }
        yg7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        yg7Var.H(1);
    }
}
