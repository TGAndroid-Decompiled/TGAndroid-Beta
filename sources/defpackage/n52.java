package defpackage;

import org.telegram.tgnet.TLRPC;
public final class n52 implements hk {
    public final byte a;
    public final t52 b;
    public final TLRPC.TL_messageMediaVenue c;

    public n52(t52 t52Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, byte b) {
        this.a = b;
        this.b = t52Var;
        this.c = tL_messageMediaVenue;
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        t52 t52Var = this.b;
        switch (b) {
            case 0:
                t52Var.o0.b(this.c, t52Var.p0, z, i, 0L);
                t52Var.b.a(true);
                return;
            default:
                t52Var.o0.b(this.c, t52Var.p0, z, i, 0L);
                t52Var.b.a(true);
                return;
        }
    }
}
