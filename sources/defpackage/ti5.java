package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class ti5 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final int c;
    public final Object d;

    public ti5(xo6 xo6Var, boolean z, int i) {
        this.a = (byte) 1;
        this.d = xo6Var;
        this.b = z;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 0:
                cn.g3(new mv1((yl5) obj, tLObject, this.c, this.b, (byte) 5));
                return;
            case 1:
                xo6 xo6Var = (xo6) obj;
                if (tLObject instanceof Vector) {
                    cn.g3(new mv1(xo6Var, (Vector) tLObject, this.b, this.c, (byte) 7));
                    return;
                }
                return;
            default:
                ((VoIPService) obj).lambda$startGroupCall$32(this.c, this.b, tLObject, tL_error);
                return;
        }
    }

    public ti5(f38 f38Var, int i, boolean z, byte b) {
        this.a = b;
        this.d = f38Var;
        this.c = i;
        this.b = z;
    }
}
