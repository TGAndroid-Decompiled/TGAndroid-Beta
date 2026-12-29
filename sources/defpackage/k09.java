package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class k09 implements RequestDelegate {
    public final byte a;
    public final m09 b;

    public k09(m09 m09Var, byte b) {
        this.a = b;
        this.b = m09Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        m09 m09Var = this.b;
        switch (b) {
            case 0:
                ?? tLMethod = new TLMethod();
                tLMethod.suggestion = "VALIDATE_PASSWORD";
                tLMethod.peer = new TLObject();
                m09Var.c.getConnectionsManager().sendRequest(tLMethod, new k09(m09Var, (byte) 1));
                return;
            default:
                m09Var.c.getMessagesController().c3(true);
                return;
        }
    }
}
