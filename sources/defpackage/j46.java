package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class j46 implements RequestDelegate {
    public final byte a;
    public final l46 b;

    public j46(l46 l46Var, byte b) {
        this.a = b;
        this.b = l46Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        l46 l46Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new dn4(l46Var, tL_error, tLObject, (byte) 29));
                return;
            default:
                cm.f3(new dg5(l46Var, tL_error, (byte) 22));
                return;
        }
    }
}
