package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hb3 implements RequestDelegate {
    public final byte a;
    public final kb3 b;

    public hb3(kb3 kb3Var, byte b) {
        this.a = b;
        this.b = kb3Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        kb3 kb3Var = this.b;
        switch (b) {
            case 0:
                ?? tLMethod = new TLMethod();
                tLMethod.suggestion = "VALIDATE_PASSWORD";
                tLMethod.peer = new TLObject();
                kb3Var.getConnectionsManager().sendRequest(tLMethod, new hb3(kb3Var, (byte) 1));
                return;
            default:
                kb3Var.getMessagesController().e3(true);
                return;
        }
    }
}
