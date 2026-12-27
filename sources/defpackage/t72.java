package defpackage;

import org.telegram.tgnet.TLRPC;
public final class t72 implements bl {
    public final byte a;
    public final a82 b;
    public final TLRPC.TL_messageMediaVenue c;

    public t72(a82 a82Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, byte b) {
        this.a = b;
        this.b = a82Var;
        this.c = tL_messageMediaVenue;
    }

    @Override
    public final void D(int i, int i2, boolean z) {
        byte b = this.a;
        a82 a82Var = this.b;
        switch (b) {
            case 0:
                a82Var.I0.b(this.c, a82Var.J0, z, i, 0L);
                a82Var.d.V(true);
                return;
            default:
                a82Var.I0.b(this.c, a82Var.J0, z, i, 0L);
                a82Var.d.V(true);
                return;
        }
    }
}
