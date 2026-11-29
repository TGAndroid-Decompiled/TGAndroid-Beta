package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ou5 implements RequestDelegate {
    public final byte a;
    public final qu5 b;

    public ou5(qu5 qu5Var, byte b) {
        this.a = b;
        this.b = qu5Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        qu5 qu5Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new gu5(qu5Var, tL_error, tLObject, (byte) 1));
                return;
            default:
                hm.c3(new hi5(qu5Var, tL_error, (byte) 12));
                return;
        }
    }
}
