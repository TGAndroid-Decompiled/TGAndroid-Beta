package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qv6 implements RequestDelegate {
    public final byte a;
    public final fw6 b;

    public qv6(fw6 fw6Var, byte b) {
        this.a = b;
        this.b = fw6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        fw6 fw6Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new ps6(fw6Var, tL_error, (byte) 8));
                return;
            default:
                cm.f3(new pv6(fw6Var, tL_error, tLObject, (byte) 1));
                return;
        }
    }
}
