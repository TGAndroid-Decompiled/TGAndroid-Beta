package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cs6 implements RequestDelegate {
    public final byte a;
    public final ns6 b;
    public final String c;

    public cs6(ns6 ns6Var, String str, byte b) {
        this.a = b;
        this.b = ns6Var;
        this.c = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        ns6 ns6Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new es6(ns6Var, tL_error, str, tLObject));
                return;
            default:
                cn.g3(new es6(ns6Var, tL_error, tLObject, str));
                return;
        }
    }
}
