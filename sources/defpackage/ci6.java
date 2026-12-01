package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ci6 implements RequestDelegate {
    public final byte a;
    public final li6 b;
    public final String c;

    public ci6(li6 li6Var, String str, byte b) {
        this.a = b;
        this.b = li6Var;
        this.c = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        li6 li6Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new ei6(li6Var, tL_error, str, tLObject));
                return;
            default:
                gl.d3(new ei6(li6Var, tL_error, tLObject, str));
                return;
        }
    }
}
