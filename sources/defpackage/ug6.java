package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ug6 implements RequestDelegate {
    public final byte a;
    public final dh6 b;
    public final String c;

    public ug6(dh6 dh6Var, String str, byte b) {
        this.a = b;
        this.b = dh6Var;
        this.c = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        dh6 dh6Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new wg6(dh6Var, tL_error, str, tLObject));
                return;
            default:
                hm.c3(new wg6(dh6Var, tL_error, tLObject, str));
                return;
        }
    }
}
