package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class do6 implements Runnable {
    public final byte a;
    public final to6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;

    public do6(to6 to6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = to6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        to6 to6Var = this.b;
        switch (b) {
            case 0:
                to6Var.g0(tLObject, tL_error);
                return;
            default:
                to6Var.getNotificationCenter().d(new do6(to6Var, tL_error, tLObject, (byte) 0));
                return;
        }
    }
}
