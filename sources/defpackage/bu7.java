package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class bu7 implements RequestDelegate {
    public final byte a;
    public final xu7 b;

    public bu7(xu7 xu7Var, byte b) {
        this.a = b;
        this.b = xu7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        xu7 xu7Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new fk7(xu7Var, tLObject, (byte) 24));
                return;
            default:
                if (tLObject instanceof y1d) {
                    xu7Var.getMessagesController().d4((y1d) tLObject, false);
                    return;
                } else {
                    xu7Var.getClass();
                    return;
                }
        }
    }
}
