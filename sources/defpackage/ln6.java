package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ln6 implements Runnable {
    public final byte a;
    public final bo6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;

    public ln6(bo6 bo6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = bo6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        bo6 bo6Var = this.b;
        switch (b) {
            case 0:
                bo6Var.g0(tLObject, tL_error);
                return;
            default:
                bo6Var.getNotificationCenter().d(new ln6(bo6Var, tL_error, tLObject, (byte) 0));
                return;
        }
    }
}
