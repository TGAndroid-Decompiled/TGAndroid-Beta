package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class rk6 implements Runnable {
    public final byte a;
    public final hl6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;

    public rk6(hl6 hl6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = hl6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        hl6 hl6Var = this.b;
        switch (b) {
            case 0:
                hl6Var.e0(tLObject, tL_error);
                return;
            default:
                hl6Var.getNotificationCenter().d(new rk6(hl6Var, tL_error, tLObject, (byte) 0));
                return;
        }
    }
}
