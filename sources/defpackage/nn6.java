package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class nn6 implements Runnable {
    public final byte a;
    public final do6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;

    public nn6(do6 do6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = do6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        do6 do6Var = this.b;
        switch (b) {
            case 0:
                do6Var.g0(tLObject, tL_error);
                return;
            default:
                do6Var.getNotificationCenter().d(new nn6(do6Var, tL_error, tLObject, (byte) 0));
                return;
        }
    }
}
