package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mj6 implements RequestDelegate {
    public final byte a;
    public final vj6 b;
    public final String c;

    public mj6(vj6 vj6Var, String str, byte b) {
        this.a = b;
        this.b = vj6Var;
        this.c = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        vj6 vj6Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new oj6(vj6Var, tL_error, str, tLObject));
                return;
            default:
                ul.e3(new oj6(vj6Var, tL_error, tLObject, str));
                return;
        }
    }
}
