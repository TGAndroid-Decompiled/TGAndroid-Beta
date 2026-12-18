package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jr6 implements RequestDelegate {
    public final byte a;
    public final kr6 b;
    public final String c;
    public final String d;

    public jr6(kr6 kr6Var, String str, String str2, byte b) {
        this.a = b;
        this.b = kr6Var;
        this.c = str;
        this.d = str2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                cm.f3(new gr6(this.b, tL_error, this.c, this.d, tLObject));
                return;
            default:
                cm.f3(new gr6(this.b, tL_error, tLObject, this.c, this.d));
                return;
        }
    }
}
