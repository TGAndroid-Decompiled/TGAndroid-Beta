package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hx6 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final long c;
    public final zg0 d;

    public hx6(zg0 zg0Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = zg0Var;
        this.b = z;
        this.c = j;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        zg0 zg0Var = this.d;
        switch (b) {
            case 0:
                am.f3(new s71((rx6) zg0Var, tLObject, this.b, this.c, (byte) 4));
                return;
            default:
                am.f3(new s71((li7) zg0Var, tLObject, this.b, this.c, (byte) 6));
                return;
        }
    }
}
