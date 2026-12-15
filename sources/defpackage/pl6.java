package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class pl6 implements RequestDelegate {
    public final byte a;
    public final yl6 b;
    public final String c;

    public pl6(yl6 yl6Var, String str, byte b) {
        this.a = b;
        this.b = yl6Var;
        this.c = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        yl6 yl6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new rl6(yl6Var, tL_error, str, tLObject));
                return;
            default:
                bm.f3(new rl6(yl6Var, tL_error, tLObject, str));
                return;
        }
    }
}
