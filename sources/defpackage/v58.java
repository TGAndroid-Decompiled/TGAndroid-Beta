package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class v58 implements RequestDelegate {
    public final byte a;
    public final x68 b;

    public v58(x68 x68Var, byte b) {
        this.a = b;
        this.b = x68Var;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        x68 x68Var = this.b;
        switch (b) {
            case 0:
                x68Var.getClass();
                pm.h3(new ky7(x68Var, jxbVar, tLObject, (byte) 4));
                return;
            case 1:
                x68Var.getClass();
                pm.h3(new dr7(x68Var, jxbVar, (byte) 27));
                return;
            case 2:
                x68Var.getClass();
                pm.h3(new r58(x68Var, (byte) 4));
                return;
            default:
                pm.h3(new dr7(x68Var, tLObject, (byte) 26));
                return;
        }
    }
}
