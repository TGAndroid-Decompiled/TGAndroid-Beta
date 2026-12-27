package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tw6 implements Runnable {
    public final byte a;
    public final jx6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;

    public tw6(jx6 jx6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = jx6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        jx6 jx6Var = this.b;
        switch (b) {
            case 0:
                jx6Var.o0(tLObject, tL_error);
                return;
            default:
                jx6Var.getNotificationCenter().d(new tw6(jx6Var, tL_error, tLObject, (byte) 0));
                return;
        }
    }
}
