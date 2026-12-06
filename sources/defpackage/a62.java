package defpackage;

import org.telegram.tgnet.TLRPC;
public final class a62 implements vj {
    public final byte a;
    public final h62 b;
    public final TLRPC.TL_messageMediaVenue c;

    public a62(h62 h62Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, byte b) {
        this.a = b;
        this.b = h62Var;
        this.c = tL_messageMediaVenue;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        h62 h62Var = this.b;
        switch (b) {
            case 0:
                h62Var.F0.b(this.c, h62Var.G0, z, i, 0L);
                h62Var.d.W(true);
                return;
            default:
                h62Var.F0.b(this.c, h62Var.G0, z, i, 0L);
                h62Var.d.W(true);
                return;
        }
    }
}
