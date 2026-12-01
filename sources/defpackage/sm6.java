package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sm6 implements Runnable {
    public final byte a;
    public final in6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;

    public sm6(in6 in6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = in6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        in6 in6Var = this.b;
        switch (b) {
            case 0:
                in6Var.f0(tLObject, tL_error);
                return;
            default:
                in6Var.getNotificationCenter().d(new sm6(in6Var, tL_error, tLObject, (byte) 0));
                return;
        }
    }
}
