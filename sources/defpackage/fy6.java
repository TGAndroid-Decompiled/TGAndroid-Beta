package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fy6 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final long c;
    public final zg0 d;

    public fy6(zg0 zg0Var, boolean z, long j, byte b) {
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
                bm.f3(new v71((py6) zg0Var, tLObject, this.b, this.c, (byte) 4));
                return;
            default:
                bm.f3(new v71((lj7) zg0Var, tLObject, this.b, this.c, (byte) 6));
                return;
        }
    }
}
