package defpackage;

import org.telegram.tgnet.TLRPC;
public final class e62 implements bk {
    public final byte a;
    public final l62 b;
    public final TLRPC.TL_messageMediaVenue c;

    public e62(l62 l62Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, byte b) {
        this.a = b;
        this.b = l62Var;
        this.c = tL_messageMediaVenue;
    }

    @Override
    public final void A(int i, int i2, boolean z) {
        byte b = this.a;
        l62 l62Var = this.b;
        switch (b) {
            case 0:
                l62Var.F0.b(this.c, l62Var.G0, z, i, 0L);
                l62Var.d.W(true);
                return;
            default:
                l62Var.F0.b(this.c, l62Var.G0, z, i, 0L);
                l62Var.d.W(true);
                return;
        }
    }
}
