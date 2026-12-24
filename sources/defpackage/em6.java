package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class em6 implements RequestDelegate {
    public final byte a;
    public final nm6 b;
    public final String c;

    public em6(nm6 nm6Var, String str, byte b) {
        this.a = b;
        this.b = nm6Var;
        this.c = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        nm6 nm6Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new gm6(nm6Var, tL_error, str, tLObject));
                return;
            default:
                bm.g3(new gm6(nm6Var, tL_error, tLObject, str));
                return;
        }
    }
}
