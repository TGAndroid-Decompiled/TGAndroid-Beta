package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class u93 implements RequestDelegate {
    public final byte a;
    public final w93 b;

    public u93(w93 w93Var, byte b) {
        this.a = b;
        this.b = w93Var;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        w93 w93Var = this.b;
        switch (b) {
            case 0:
                ?? tLMethod = new TLMethod();
                tLMethod.suggestion = "VALIDATE_PASSWORD";
                tLMethod.peer = new TLObject();
                w93Var.getConnectionsManager().sendRequest(tLMethod, new u93(w93Var, (byte) 1));
                return;
            default:
                w93Var.getMessagesController().c3(true);
                return;
        }
    }
}
