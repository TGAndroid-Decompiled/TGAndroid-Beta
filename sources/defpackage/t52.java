package defpackage;

import org.telegram.tgnet.TLRPC;
public final class t52 implements ok {
    public final byte a;
    public final a62 b;
    public final TLRPC.TL_messageMediaVenue c;

    public t52(a62 a62Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, byte b) {
        this.a = b;
        this.b = a62Var;
        this.c = tL_messageMediaVenue;
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        byte b = this.a;
        a62 a62Var = this.b;
        switch (b) {
            case 0:
                a62Var.I0.c(this.c, a62Var.J0, z, i, 0L);
                a62Var.d.V(true);
                return;
            default:
                a62Var.I0.c(this.c, a62Var.J0, z, i, 0L);
                a62Var.d.V(true);
                return;
        }
    }
}
