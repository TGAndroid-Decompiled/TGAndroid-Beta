package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ml6 implements RequestDelegate {
    public final byte a;
    public final vl6 b;
    public final String c;

    public ml6(vl6 vl6Var, String str, byte b) {
        this.a = b;
        this.b = vl6Var;
        this.c = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        vl6 vl6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new ol6(vl6Var, tL_error, str, tLObject));
                return;
            default:
                bm.f3(new ol6(vl6Var, tL_error, tLObject, str));
                return;
        }
    }
}
