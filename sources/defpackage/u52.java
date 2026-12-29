package defpackage;

import org.telegram.tgnet.TLRPC;
public final class u52 implements ok {
    public final byte a;
    public final b62 b;
    public final TLRPC.TL_messageMediaVenue c;

    public u52(b62 b62Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, byte b) {
        this.a = b;
        this.b = b62Var;
        this.c = tL_messageMediaVenue;
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        byte b = this.a;
        b62 b62Var = this.b;
        switch (b) {
            case 0:
                b62Var.I0.c(this.c, b62Var.J0, z, i, 0L);
                b62Var.d.W(true);
                return;
            default:
                b62Var.I0.c(this.c, b62Var.J0, z, i, 0L);
                b62Var.d.W(true);
                return;
        }
    }
}
