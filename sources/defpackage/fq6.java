package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fq6 implements Runnable {
    public final byte a;
    public final vq6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;

    public fq6(vq6 vq6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = vq6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        vq6 vq6Var = this.b;
        switch (b) {
            case 0:
                vq6Var.h0(tLObject, tL_error);
                return;
            default:
                vq6Var.getNotificationCenter().d(new fq6(vq6Var, tL_error, tLObject, (byte) 0));
                return;
        }
    }
}
