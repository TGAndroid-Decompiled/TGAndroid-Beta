package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ty8 implements RequestDelegate {
    public final byte a;
    public final vy8 b;

    public ty8(vy8 vy8Var, byte b) {
        this.a = b;
        this.b = vy8Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        vy8 vy8Var = this.b;
        switch (b) {
            case 0:
                ?? tLMethod = new TLMethod();
                tLMethod.suggestion = "VALIDATE_PASSWORD";
                tLMethod.peer = new TLObject();
                vy8Var.c.getConnectionsManager().sendRequest(tLMethod, new ty8(vy8Var, (byte) 1));
                return;
            default:
                vy8Var.c.getMessagesController().e3(true);
                return;
        }
    }
}
