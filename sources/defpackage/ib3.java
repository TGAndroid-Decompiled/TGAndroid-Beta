package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ib3 implements RequestDelegate {
    public final byte a;
    public final lb3 b;

    public ib3(lb3 lb3Var, byte b) {
        this.a = b;
        this.b = lb3Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        lb3 lb3Var = this.b;
        switch (b) {
            case 0:
                ?? tLMethod = new TLMethod();
                tLMethod.suggestion = "VALIDATE_PASSWORD";
                tLMethod.peer = new TLObject();
                lb3Var.getConnectionsManager().sendRequest(tLMethod, new ib3(lb3Var, (byte) 1));
                return;
            default:
                lb3Var.getMessagesController().c3(true);
                return;
        }
    }
}
