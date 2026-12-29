package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class lr6 implements Runnable {
    public final byte a;
    public final sr6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;

    public lr6(sr6 sr6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = sr6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        sr6 sr6Var = this.b;
        switch (b) {
            case 0:
                sr6Var.getNotificationCenter().d(new lr6(sr6Var, tL_error, tLObject, (byte) 1));
                return;
            default:
                sr6Var.o0(tLObject, tL_error);
                return;
        }
    }
}
