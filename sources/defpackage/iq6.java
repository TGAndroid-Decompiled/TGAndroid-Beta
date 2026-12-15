package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class iq6 implements Runnable {
    public final byte a;
    public final yq6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;

    public iq6(yq6 yq6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = yq6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        yq6 yq6Var = this.b;
        switch (b) {
            case 0:
                yq6Var.h0(tLObject, tL_error);
                return;
            default:
                yq6Var.getNotificationCenter().d(new iq6(yq6Var, tL_error, tLObject, (byte) 0));
                return;
        }
    }
}
