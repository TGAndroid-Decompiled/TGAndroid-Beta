package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class dq6 implements Runnable {
    public final byte a;
    public final tq6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;

    public dq6(tq6 tq6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = tq6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        tq6 tq6Var = this.b;
        switch (b) {
            case 0:
                tq6Var.h0(tLObject, tL_error);
                return;
            default:
                tq6Var.getNotificationCenter().d(new dq6(tq6Var, tL_error, tLObject, (byte) 0));
                return;
        }
    }
}
