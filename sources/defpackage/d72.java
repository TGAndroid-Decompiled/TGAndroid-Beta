package defpackage;

import org.telegram.tgnet.TLRPC;
public final class d72 implements ck {
    public final byte a;
    public final k72 b;
    public final TLRPC.TL_messageMediaVenue c;

    public d72(k72 k72Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, byte b) {
        this.a = b;
        this.b = k72Var;
        this.c = tL_messageMediaVenue;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        k72 k72Var = this.b;
        switch (b) {
            case 0:
                k72Var.I0.b(this.c, k72Var.J0, z, i, 0L);
                k72Var.d.V(true);
                return;
            default:
                k72Var.I0.b(this.c, k72Var.J0, z, i, 0L);
                k72Var.d.V(true);
                return;
        }
    }
}
