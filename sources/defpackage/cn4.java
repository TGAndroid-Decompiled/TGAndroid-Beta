package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cn4 implements RequestDelegate {
    public final byte a;
    public final zn4 b;

    public cn4(zn4 zn4Var, byte b) {
        this.a = b;
        this.b = zn4Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        zn4 zn4Var = this.b;
        switch (b) {
            case 0:
                an.h3(new en4(zn4Var, tLObject, (byte) 2));
                return;
            default:
                zn4Var.getClass();
                an.h3(new p33(zn4Var, tL_error, tLObject, (byte) 29));
                return;
        }
    }
}
