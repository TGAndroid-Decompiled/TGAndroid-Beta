package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qs7 implements RequestDelegate {
    public final byte a;
    public final mt7 b;

    public qs7(mt7 mt7Var, byte b) {
        this.a = b;
        this.b = mt7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        mt7 mt7Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new fl7(mt7Var, tLObject, (byte) 10));
                return;
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    mt7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    mt7Var.getClass();
                    return;
                }
        }
    }
}
