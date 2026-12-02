package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mn6 implements Runnable {
    public final byte a;
    public final co6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;

    public mn6(co6 co6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = co6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        co6 co6Var = this.b;
        switch (b) {
            case 0:
                co6Var.g0(tLObject, tL_error);
                return;
            default:
                co6Var.getNotificationCenter().d(new mn6(co6Var, tL_error, tLObject, (byte) 0));
                return;
        }
    }
}
