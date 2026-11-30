package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class eh6 implements RequestDelegate {
    public final byte a;
    public final nh6 b;
    public final String c;

    public eh6(nh6 nh6Var, String str, byte b) {
        this.a = b;
        this.b = nh6Var;
        this.c = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        nh6 nh6Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new gh6(nh6Var, tL_error, str, tLObject));
                return;
            default:
                hl.d3(new gh6(nh6Var, tL_error, tLObject, str));
                return;
        }
    }
}
