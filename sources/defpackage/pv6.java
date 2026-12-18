package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class pv6 implements Runnable {
    public final byte a;
    public final fw6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;

    public pv6(fw6 fw6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = fw6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        fw6 fw6Var = this.b;
        switch (b) {
            case 0:
                fw6Var.n0(tLObject, tL_error);
                return;
            default:
                fw6Var.getNotificationCenter().d(new pv6(fw6Var, tL_error, tLObject, (byte) 0));
                return;
        }
    }
}
