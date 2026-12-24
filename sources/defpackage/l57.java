package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class l57 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final long c;
    public final li0 d;

    public l57(li0 li0Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = li0Var;
        this.b = z;
        this.c = j;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        li0 li0Var = this.d;
        switch (b) {
            case 0:
                cn.g3(new m91((x57) li0Var, tLObject, this.b, this.c, (byte) 4));
                return;
            default:
                cn.g3(new m91((pq7) li0Var, tLObject, this.b, this.c, (byte) 6));
                return;
        }
    }
}
