package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class qc5 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final int c;
    public final Object d;

    public qc5(hi6 hi6Var, boolean z, int i) {
        this.a = (byte) 1;
        this.d = hi6Var;
        this.b = z;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 0:
                bm.f3(new wt1((uf5) obj, tLObject, this.c, this.b, (byte) 5));
                return;
            case 1:
                hi6 hi6Var = (hi6) obj;
                if (tLObject instanceof Vector) {
                    bm.f3(new wt1(hi6Var, (Vector) tLObject, this.b, this.c, (byte) 7));
                    return;
                }
                return;
            default:
                ((VoIPService) obj).lambda$startGroupCall$32(this.c, this.b, tLObject, tL_error);
                return;
        }
    }

    public qc5(nv7 nv7Var, int i, boolean z, byte b) {
        this.a = b;
        this.d = nv7Var;
        this.c = i;
        this.b = z;
    }
}
