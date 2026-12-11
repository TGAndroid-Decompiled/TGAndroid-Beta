package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qk6 implements RequestDelegate {
    public final byte a;
    public final zk6 b;
    public final String c;

    public qk6(zk6 zk6Var, String str, byte b) {
        this.a = b;
        this.b = zk6Var;
        this.c = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        zk6 zk6Var = this.b;
        switch (b) {
            case 0:
                am.f3(new sk6(zk6Var, tL_error, str, tLObject));
                return;
            default:
                am.f3(new sk6(zk6Var, tL_error, tLObject, str));
                return;
        }
    }
}
