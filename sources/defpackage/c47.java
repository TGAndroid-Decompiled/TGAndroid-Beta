package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class c47 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final long c;
    public final kh0 d;

    public c47(kh0 kh0Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = kh0Var;
        this.b = z;
        this.c = j;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        kh0 kh0Var = this.d;
        switch (b) {
            case 0:
                cm.f3(new m81((l47) kh0Var, tLObject, this.b, this.c, (byte) 4));
                return;
            default:
                cm.f3(new m81((ep7) kh0Var, tLObject, this.b, this.c, (byte) 6));
                return;
        }
    }
}
