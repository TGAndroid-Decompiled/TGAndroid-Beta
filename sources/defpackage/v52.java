package defpackage;

import org.telegram.tgnet.TLRPC;
public final class v52 implements oj {
    public final byte a;
    public final c62 b;
    public final TLRPC.TL_messageMediaVenue c;

    public v52(c62 c62Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, byte b) {
        this.a = b;
        this.b = c62Var;
        this.c = tL_messageMediaVenue;
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        c62 c62Var = this.b;
        switch (b) {
            case 0:
                c62Var.F0.b(this.c, c62Var.G0, z, i, 0L);
                c62Var.d.W(true);
                return;
            default:
                c62Var.F0.b(this.c, c62Var.G0, z, i, 0L);
                c62Var.d.W(true);
                return;
        }
    }
}
