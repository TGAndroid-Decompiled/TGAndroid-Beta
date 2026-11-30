package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class vl6 implements Runnable {
    public final byte a;
    public final lm6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;

    public vl6(lm6 lm6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = lm6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        lm6 lm6Var = this.b;
        switch (b) {
            case 0:
                lm6Var.f0(tLObject, tL_error);
                return;
            default:
                lm6Var.getNotificationCenter().d(new vl6(lm6Var, tL_error, tLObject, (byte) 0));
                return;
        }
    }
}
