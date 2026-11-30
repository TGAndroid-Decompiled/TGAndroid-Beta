package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class g85 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final int c;
    public final Object d;

    public g85(xd6 xd6Var, boolean z, int i) {
        this.a = (byte) 1;
        this.d = xd6Var;
        this.b = z;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 0:
                hl.d3(new rs1((lb5) obj, tLObject, this.c, this.b, (byte) 4));
                return;
            case 1:
                xd6 xd6Var = (xd6) obj;
                if (tLObject instanceof Vector) {
                    hl.d3(new rs1(xd6Var, (Vector) tLObject, this.b, this.c, (byte) 6));
                    return;
                }
                return;
            default:
                ((VoIPService) obj).lambda$startGroupCall$32(this.c, this.b, tLObject, tL_error);
                return;
        }
    }

    public g85(hq7 hq7Var, int i, boolean z, byte b) {
        this.a = b;
        this.d = hq7Var;
        this.c = i;
        this.b = z;
    }
}
