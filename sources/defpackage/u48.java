package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class u48 implements RequestDelegate {
    public final byte a;
    public final a68 b;

    public u48(a68 a68Var, byte b) {
        this.a = b;
        this.b = a68Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        a68 a68Var = this.b;
        switch (b) {
            case 0:
                a68Var.getClass();
                ol.d3(new th7(a68Var, tL_error, tLObject, (byte) 22));
                return;
            case 1:
                a68Var.getClass();
                ol.d3(new rp7(a68Var, tL_error, (byte) 27));
                return;
            case 2:
                a68Var.getClass();
                ol.d3(new q48(a68Var, (byte) 5));
                return;
            default:
                ol.d3(new rp7(a68Var, tLObject, (byte) 26));
                return;
        }
    }
}
