package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class jv8 implements RequestDelegate {
    public final byte a;
    public final kv8 b;

    public jv8(kv8 kv8Var, byte b) {
        this.a = b;
        this.b = kv8Var;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        kv8 kv8Var = this.b;
        switch (b) {
            case 0:
                ?? tLMethod = new TLMethod();
                tLMethod.suggestion = "VALIDATE_PASSWORD";
                tLMethod.peer = new TLObject();
                kv8Var.c.getConnectionsManager().sendRequest(tLMethod, new jv8(kv8Var, (byte) 1));
                return;
            default:
                kv8Var.c.getMessagesController().c3(true);
                return;
        }
    }
}
