package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class rl6 implements RequestDelegate {
    public final byte a;
    public final am6 b;
    public final String c;

    public rl6(am6 am6Var, String str, byte b) {
        this.a = b;
        this.b = am6Var;
        this.c = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        am6 am6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new tl6(am6Var, tL_error, str, tLObject));
                return;
            default:
                bm.f3(new tl6(am6Var, tL_error, tLObject, str));
                return;
        }
    }
}
