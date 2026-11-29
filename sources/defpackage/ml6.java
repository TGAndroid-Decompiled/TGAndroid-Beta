package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ml6 implements Runnable {
    public final byte a;
    public final cm6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;

    public ml6(cm6 cm6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = cm6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        cm6 cm6Var = this.b;
        switch (b) {
            case 0:
                cm6Var.g0(tLObject, tL_error);
                return;
            default:
                cm6Var.getNotificationCenter().d(new ml6(cm6Var, tL_error, tLObject, (byte) 0));
                return;
        }
    }
}
