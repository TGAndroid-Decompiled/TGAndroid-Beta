package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tm6 implements Runnable {
    public final byte a;
    public final jn6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;

    public tm6(jn6 jn6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = jn6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        jn6 jn6Var = this.b;
        switch (b) {
            case 0:
                jn6Var.f0(tLObject, tL_error);
                return;
            default:
                jn6Var.getNotificationCenter().d(new tm6(jn6Var, tL_error, tLObject, (byte) 0));
                return;
        }
    }
}
