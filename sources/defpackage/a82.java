package defpackage;

import org.telegram.tgnet.TLRPC;
public final class a82 implements cl {
    public final byte a;
    public final h82 b;
    public final TLRPC.TL_messageMediaVenue c;

    public a82(h82 h82Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, byte b) {
        this.a = b;
        this.b = h82Var;
        this.c = tL_messageMediaVenue;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        h82 h82Var = this.b;
        switch (b) {
            case 0:
                h82Var.I0.b(this.c, h82Var.J0, z, i, 0L);
                h82Var.d.V(true);
                return;
            default:
                h82Var.I0.b(this.c, h82Var.J0, z, i, 0L);
                h82Var.d.V(true);
                return;
        }
    }
}
