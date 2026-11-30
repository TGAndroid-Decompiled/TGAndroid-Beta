package defpackage;

import org.telegram.tgnet.TLRPC;
public final class r42 implements gj {
    public final byte a;
    public final x42 b;
    public final TLRPC.TL_messageMediaVenue c;

    public r42(x42 x42Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, byte b) {
        this.a = b;
        this.b = x42Var;
        this.c = tL_messageMediaVenue;
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        x42 x42Var = this.b;
        switch (b) {
            case 0:
                x42Var.o0.b(this.c, x42Var.p0, z, i, 0L);
                x42Var.b.a(true);
                return;
            default:
                x42Var.o0.b(this.c, x42Var.p0, z, i, 0L);
                x42Var.b.a(true);
                return;
        }
    }
}
