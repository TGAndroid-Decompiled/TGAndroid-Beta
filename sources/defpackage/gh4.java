package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class gh4 implements RequestDelegate {
    public final byte a;
    public final yh4 b;

    public gh4(yh4 yh4Var, byte b) {
        this.a = b;
        this.b = yh4Var;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        yh4 yh4Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new hh4(yh4Var, tLObject, (byte) 2));
                return;
            default:
                yh4Var.getClass();
                pm.h3(new ih4(yh4Var, jxbVar, tLObject, (byte) 0));
                return;
        }
    }
}
