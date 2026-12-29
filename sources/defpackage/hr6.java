package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hr6 implements Runnable {
    public final byte a;
    public final sr6 b;
    public final o2c c;
    public final TLRPC.TL_error d;
    public final TLObject e;
    public final boolean f;

    public hr6(sr6 sr6Var, o2c o2cVar, TLRPC.TL_error tL_error, TLObject tLObject, boolean z, byte b) {
        this.a = b;
        this.b = sr6Var;
        this.c = o2cVar;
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
                sr6 sr6Var = this.b;
                sr6Var.getNotificationCenter().d(new hr6(sr6Var, this.c, this.d, this.e, this.f, (byte) 0));
                return;
        }
    }
}
