package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class na5 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final int c;
    public final Object d;

    public na5(fg6 fg6Var, boolean z, int i) {
        this.a = (byte) 1;
        this.d = fg6Var;
        this.b = z;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 0:
                ul.e3(new vt1((td5) obj, tLObject, this.c, this.b, (byte) 5));
                return;
            case 1:
                fg6 fg6Var = (fg6) obj;
                if (tLObject instanceof Vector) {
                    ul.e3(new vt1(fg6Var, (Vector) tLObject, this.b, this.c, (byte) 7));
                    return;
                }
                return;
            default:
                ((VoIPService) obj).lambda$startGroupCall$32(this.c, this.b, tLObject, tL_error);
                return;
        }
    }

    public na5(ut7 ut7Var, int i, boolean z, byte b) {
        this.a = b;
        this.d = ut7Var;
        this.c = i;
        this.b = z;
    }
}
