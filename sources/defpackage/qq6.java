package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qq6 implements Runnable {
    public final byte a;
    public final xq6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;

    public qq6(xq6 xq6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = xq6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        xq6 xq6Var = this.b;
        switch (b) {
            case 0:
                xq6Var.getNotificationCenter().d(new qq6(xq6Var, tL_error, tLObject, (byte) 1));
                return;
            default:
                xq6Var.o0(tLObject, tL_error);
                return;
        }
    }
}
