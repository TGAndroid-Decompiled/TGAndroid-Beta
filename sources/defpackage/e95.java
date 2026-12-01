package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class e95 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final int c;
    public final Object d;

    public e95(ve6 ve6Var, boolean z, int i) {
        this.a = (byte) 1;
        this.d = ve6Var;
        this.b = z;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 0:
                gl.d3(new dt1((jc5) obj, tLObject, this.c, this.b, (byte) 5));
                return;
            case 1:
                ve6 ve6Var = (ve6) obj;
                if (tLObject instanceof Vector) {
                    gl.d3(new dt1(ve6Var, (Vector) tLObject, this.b, this.c, (byte) 7));
                    return;
                }
                return;
            default:
                ((VoIPService) obj).lambda$startGroupCall$32(this.c, this.b, tLObject, tL_error);
                return;
        }
    }

    public e95(jr7 jr7Var, int i, boolean z, byte b) {
        this.a = b;
        this.d = jr7Var;
        this.c = i;
        this.b = z;
    }
}
