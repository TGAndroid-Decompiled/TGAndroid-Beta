package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class g79 implements RequestDelegate {
    public final byte a;
    public final i79 b;

    public g79(i79 i79Var, byte b) {
        this.a = b;
        this.b = i79Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        i79 i79Var = this.b;
        switch (b) {
            case 0:
                ?? tLMethod = new TLMethod();
                tLMethod.suggestion = "VALIDATE_PASSWORD";
                tLMethod.peer = new TLRPC.TL_inputPeerEmpty();
                i79Var.c.getConnectionsManager().sendRequest(tLMethod, new g79(i79Var, (byte) 1));
                return;
            default:
                i79Var.c.getMessagesController().e3(true);
                return;
        }
    }
}
