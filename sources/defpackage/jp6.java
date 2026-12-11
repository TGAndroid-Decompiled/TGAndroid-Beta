package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jp6 implements Runnable {
    public final byte a;
    public final zp6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;

    public jp6(zp6 zp6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = zp6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        zp6 zp6Var = this.b;
        switch (b) {
            case 0:
                zp6Var.h0(tLObject, tL_error);
                return;
            default:
                zp6Var.getNotificationCenter().d(new jp6(zp6Var, tL_error, tLObject, (byte) 0));
                return;
        }
    }
}
