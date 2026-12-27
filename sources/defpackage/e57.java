package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class e57 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final long c;
    public final ii0 d;

    public e57(ii0 ii0Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = ii0Var;
        this.b = z;
        this.c = j;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ii0 ii0Var = this.d;
        switch (b) {
            case 0:
                an.h3(new g91((q57) ii0Var, tLObject, this.b, this.c, (byte) 4));
                return;
            default:
                an.h3(new g91((kq7) ii0Var, tLObject, this.b, this.c, (byte) 6));
                return;
        }
    }
}
