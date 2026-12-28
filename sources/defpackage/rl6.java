package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class rl6 implements RequestDelegate {
    public final byte a;
    public final bm6 b;
    public final String c;

    public rl6(bm6 bm6Var, String str, byte b) {
        this.a = b;
        this.b = bm6Var;
        this.c = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        bm6 bm6Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new tl6(bm6Var, tL_error, str, tLObject));
                return;
            default:
                nm.h3(new tl6(bm6Var, tL_error, tLObject, str));
                return;
        }
    }
}
