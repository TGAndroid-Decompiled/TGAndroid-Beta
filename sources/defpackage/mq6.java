package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mq6 implements Runnable {
    public final byte a;
    public final xq6 b;
    public final xzb c;
    public final TLRPC.TL_error d;
    public final TLObject e;
    public final boolean f;

    public mq6(xq6 xq6Var, xzb xzbVar, TLRPC.TL_error tL_error, TLObject tLObject, boolean z, byte b) {
        this.a = b;
        this.b = xq6Var;
        this.c = xzbVar;
        this.d = tL_error;
        this.e = tLObject;
        this.f = z;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.p0(this.c, this.d, this.e, this.f);
                return;
            default:
                xq6 xq6Var = this.b;
                xq6Var.getNotificationCenter().d(new mq6(xq6Var, this.c, this.d, this.e, this.f, (byte) 0));
                return;
        }
    }
}
