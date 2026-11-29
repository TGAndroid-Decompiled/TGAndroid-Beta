package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tf4 implements RequestDelegate {
    public final byte a;
    public final rg4 b;

    public tf4(rg4 rg4Var, byte b) {
        this.a = b;
        this.b = rg4Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        rg4 rg4Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new lx3(rg4Var, tLObject, (byte) 29));
                return;
            default:
                rg4Var.getClass();
                hm.c3(new wf4((Object) rg4Var, (Object) tL_error, (Object) tLObject, (byte) 0));
                return;
        }
    }
}
