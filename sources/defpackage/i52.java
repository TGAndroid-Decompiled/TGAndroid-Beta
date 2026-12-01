package defpackage;

import org.telegram.tgnet.TLRPC;
public final class i52 implements gj {
    public final byte a;
    public final p52 b;
    public final TLRPC.TL_messageMediaVenue c;

    public i52(p52 p52Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, byte b) {
        this.a = b;
        this.b = p52Var;
        this.c = tL_messageMediaVenue;
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        p52 p52Var = this.b;
        switch (b) {
            case 0:
                p52Var.F0.b(this.c, p52Var.G0, z, i, 0L);
                p52Var.d.W(true);
                return;
            default:
                p52Var.F0.b(this.c, p52Var.G0, z, i, 0L);
                p52Var.d.W(true);
                return;
        }
    }
}
