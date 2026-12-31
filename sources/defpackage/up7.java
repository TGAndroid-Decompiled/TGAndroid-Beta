package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class up7 implements RequestDelegate {
    public final byte a;
    public final rq7 b;

    public up7(rq7 rq7Var, byte b) {
        this.a = b;
        this.b = rq7Var;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        rq7 rq7Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new zf7(rq7Var, tLObject, (byte) 24));
                return;
            default:
                if (tLObject instanceof g8d) {
                    rq7Var.getMessagesController().d4((g8d) tLObject, false);
                    return;
                } else {
                    rq7Var.getClass();
                    return;
                }
        }
    }
}
