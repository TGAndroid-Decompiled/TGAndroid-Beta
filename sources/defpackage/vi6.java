package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class vi6 implements RequestDelegate {
    public final byte a;
    public final ej6 b;
    public final String c;

    public vi6(ej6 ej6Var, String str, byte b) {
        this.a = b;
        this.b = ej6Var;
        this.c = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        ej6 ej6Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new xi6(ej6Var, tL_error, str, tLObject));
                return;
            default:
                ol.d3(new xi6(ej6Var, tL_error, tLObject, str));
                return;
        }
    }
}
