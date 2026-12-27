package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ko7 implements ts7 {
    public final kq7 a;
    public final long b;
    public final int c;
    public final boolean d;
    public final TLRPC.InputPeer e;
    public final long f;

    public ko7(kq7 kq7Var, long j, int i, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.a = kq7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = inputPeer;
        this.f = j2;
    }

    @Override
    public final void a(int i) {
        kq7 kq7Var = this.a;
        long e = kq7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            kq7Var.J1().b();
        }
        kq7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        kq7Var.H(1);
    }
}
