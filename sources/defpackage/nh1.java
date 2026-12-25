package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class nh1 implements RequestDelegate {
    public final byte a = 1;
    public final int b;
    public final boolean c;
    public final String d;
    public final boolean e;
    public final Object f;
    public final Object g;

    public nh1(ph1 ph1Var, String str, int i, boolean z, TLRPC.TL_username tL_username, boolean z2) {
        this.f = ph1Var;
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
                cn.g3(new oh1((ph1) obj2, this.d, tLObject, this.b, this.c, tL_error, (TLRPC.TL_username) obj, this.e));
                return;
            default:
                cn.g3(new qz7((o08) obj2, tLObject, (k08) obj, this.b, this.c, this.d, this.e));
                return;
        }
    }

    public nh1(o08 o08Var, k08 k08Var, int i, boolean z, String str, boolean z2) {
        this.f = o08Var;
        this.g = k08Var;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = z2;
    }
}
