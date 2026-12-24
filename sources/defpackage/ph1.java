package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ph1 implements RequestDelegate {
    public final byte a = 1;
    public final int b;
    public final boolean c;
    public final String d;
    public final boolean e;
    public final Object f;
    public final Object g;

    public ph1(rh1 rh1Var, String str, int i, boolean z, TLRPC.TL_username tL_username, boolean z2) {
        this.f = rh1Var;
        this.d = str;
        this.b = i;
        this.c = z;
        this.g = tL_username;
        this.e = z2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        switch (b) {
            case 0:
                cn.g3(new qh1((rh1) obj2, this.d, tLObject, this.b, this.c, tL_error, (TLRPC.TL_username) obj, this.e));
                return;
            default:
                cn.g3(new e08((c18) obj2, tLObject, (y08) obj, this.b, this.c, this.d, this.e));
                return;
        }
    }

    public ph1(c18 c18Var, y08 y08Var, int i, boolean z, String str, boolean z2) {
        this.f = c18Var;
        this.g = y08Var;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = z2;
    }
}
