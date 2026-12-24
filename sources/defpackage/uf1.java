package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class uf1 implements RequestDelegate {
    public final byte a = 1;
    public final int b;
    public final boolean c;
    public final String d;
    public final boolean e;
    public final Object f;
    public final Object g;

    public uf1(wf1 wf1Var, String str, int i, boolean z, TLRPC.TL_username tL_username, boolean z2) {
        this.f = wf1Var;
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
                bm.g3(new vf1((wf1) obj2, this.d, tLObject, this.b, this.c, tL_error, (TLRPC.TL_username) obj, this.e));
                return;
            default:
                bm.g3(new st7((su7) obj2, tLObject, (ou7) obj, this.b, this.c, this.d, this.e));
                return;
        }
    }

    public uf1(su7 su7Var, ou7 ou7Var, int i, boolean z, String str, boolean z2) {
        this.f = su7Var;
        this.g = ou7Var;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = z2;
    }
}
