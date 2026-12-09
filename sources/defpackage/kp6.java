package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kp6 implements Runnable {
    public final byte a;
    public final aq6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;

    public kp6(aq6 aq6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = aq6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        aq6 aq6Var = this.b;
        switch (b) {
            case 0:
                aq6Var.g0(tLObject, tL_error);
                return;
            default:
                aq6Var.getNotificationCenter().d(new kp6(aq6Var, tL_error, tLObject, (byte) 0));
                return;
        }
    }
}
