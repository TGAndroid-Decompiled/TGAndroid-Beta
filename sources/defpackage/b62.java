package defpackage;

import org.telegram.tgnet.TLRPC;
public final class b62 implements bk {
    public final byte a;
    public final i62 b;
    public final TLRPC.TL_messageMediaVenue c;

    public b62(i62 i62Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, byte b) {
        this.a = b;
        this.b = i62Var;
        this.c = tL_messageMediaVenue;
    }

    @Override
    public final void H(int i, int i2, boolean z) {
        byte b = this.a;
        i62 i62Var = this.b;
        switch (b) {
            case 0:
                i62Var.F0.b(this.c, i62Var.G0, z, i, 0L);
                i62Var.d.W(true);
                return;
            default:
                i62Var.F0.b(this.c, i62Var.G0, z, i, 0L);
                i62Var.d.W(true);
                return;
        }
    }
}
