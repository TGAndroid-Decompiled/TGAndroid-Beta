package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ee3 implements RequestDelegate {
    public final byte a;
    public final he3 b;

    public ee3(he3 he3Var, byte b) {
        this.a = b;
        this.b = he3Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        he3 he3Var = this.b;
        switch (b) {
            case 0:
                ?? tLMethod = new TLMethod();
                tLMethod.suggestion = "VALIDATE_PASSWORD";
                tLMethod.peer = new TLRPC.TL_inputPeerEmpty();
                he3Var.getConnectionsManager().sendRequest(tLMethod, new ee3(he3Var, (byte) 1));
                return;
            default:
                he3Var.getMessagesController().e3(true);
                return;
        }
    }
}
