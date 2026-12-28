package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fm6 implements RequestDelegate {
    public final byte a;
    public final gm6 b;
    public final String c;
    public final String d;

    public fm6(gm6 gm6Var, String str, String str2, byte b) {
        this.a = b;
        this.b = gm6Var;
        this.c = str;
        this.d = str2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                nm.h3(new cm6(this.b, tL_error, this.c, this.d, tLObject));
                return;
            default:
                nm.h3(new cm6(this.b, tL_error, tLObject, this.c, this.d));
                return;
        }
    }
}
